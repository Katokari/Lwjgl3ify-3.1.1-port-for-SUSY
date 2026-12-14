package me.eigenraven.lwjgl3ify.rfb.transformers;

import static org.objectweb.asm.Opcodes.INVOKESTATIC;
import static org.objectweb.asm.Opcodes.INVOKEVIRTUAL;

import java.util.jar.Manifest;

import org.intellij.lang.annotations.Pattern;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

import com.gtnewhorizons.retrofuturabootstrap.api.BytePatternMatcher;
import com.gtnewhorizons.retrofuturabootstrap.api.ClassHeaderMetadata;
import com.gtnewhorizons.retrofuturabootstrap.api.ClassNodeHandle;
import com.gtnewhorizons.retrofuturabootstrap.api.ExtensibleClassLoader;
import com.gtnewhorizons.retrofuturabootstrap.api.RfbClassTransformer;

public class FinalFieldRedirectTransformer implements RfbClassTransformer {

    private static final String HELPER_OWNER = "me/eigenraven/lwjgl3ify/redirects/FinalFieldHelper";

    private static final BytePatternMatcher MATCHER = new BytePatternMatcher(
        new String[] { "java/lang/reflect/Field", "unreflectSetter" },
        BytePatternMatcher.Mode.Contains);

    @Pattern("[a-z0-9-]+")
    @Override
    public @NotNull String id() {
        return "final-field-redirect";
    }

    @Override
    public @NotNull String @Nullable [] sortAfter() {
        return new String[] { "mixin:mixin" };
    }

    @Override
    public boolean shouldTransformClass(@NotNull ExtensibleClassLoader classLoader,
        @NotNull RfbClassTransformer.Context context, @Nullable Manifest manifest, @NotNull String className,
        @NotNull ClassNodeHandle classNode) {
        if (!classNode.isPresent()) {
            return false;
        }
        if (className.startsWith("me.eigenraven.lwjgl3ify.") || className.startsWith("org.lwjgl")
            || className.startsWith("com.gtnewhorizons.retrofuturabootstrap.")
            || className.startsWith("org.spongepowered.")
            || className.startsWith("zone.rong.mixinbooter.")
            || className.startsWith("com.llamalad7.mixinextras.")
            || className.startsWith("net.minecraftforge.registries.ObjectHolderRef")) {
            return false;
        }
        if (!classNode.isOriginal()) {
            return true;
        }
        final ClassHeaderMetadata metadata = classNode.getOriginalMetadata();
        return metadata != null && metadata.matchesBytes(classNode.getOriginalBytes(), MATCHER);
    }

    @Override
    public boolean transformClassIfNeeded(@NotNull ExtensibleClassLoader classLoader,
        @NotNull RfbClassTransformer.Context context, @Nullable Manifest manifest, @NotNull String className,
        @NotNull ClassNodeHandle classNode) {
        final ClassNode node = classNode.getNode();
        if (node == null || node.methods == null) {
            return false;
        }
        boolean modified = false;
        for (final MethodNode mn : node.methods) {
            if (mn.instructions == null) {
                continue;
            }
            for (final AbstractInsnNode insn : mn.instructions) {
                if (insn.getOpcode() != INVOKEVIRTUAL || !(insn instanceof MethodInsnNode minsn)) {
                    continue;
                }
                if ("java/lang/Class".equals(minsn.owner) && "getDeclaredField".equals(minsn.name)
                    && "(Ljava/lang/String;)Ljava/lang/reflect/Field;".equals(minsn.desc)) {
                    minsn.setOpcode(INVOKESTATIC);
                    minsn.owner = HELPER_OWNER;
                    minsn.desc = "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;";
                    minsn.itf = false;
                    modified = true;
                } else if ("java/lang/reflect/Field".equals(minsn.owner)) {
                    final String newDesc = switch (minsn.name) {
                        case "set" -> "(Ljava/lang/Object;Ljava/lang/Object;)V".equals(minsn.desc)
                            ? "(Ljava/lang/reflect/Field;Ljava/lang/Object;Ljava/lang/Object;)V"
                            : null;
                        case "setInt" -> "(Ljava/lang/Object;I)V".equals(minsn.desc)
                            ? "(Ljava/lang/reflect/Field;Ljava/lang/Object;I)V"
                            : null;
                        case "setBoolean" -> "(Ljava/lang/Object;Z)V".equals(minsn.desc)
                            ? "(Ljava/lang/reflect/Field;Ljava/lang/Object;Z)V"
                            : null;
                        case "setByte" -> "(Ljava/lang/Object;B)V".equals(minsn.desc)
                            ? "(Ljava/lang/reflect/Field;Ljava/lang/Object;B)V"
                            : null;
                        case "setChar" -> "(Ljava/lang/Object;C)V".equals(minsn.desc)
                            ? "(Ljava/lang/reflect/Field;Ljava/lang/Object;C)V"
                            : null;
                        case "setShort" -> "(Ljava/lang/Object;S)V".equals(minsn.desc)
                            ? "(Ljava/lang/reflect/Field;Ljava/lang/Object;S)V"
                            : null;
                        case "setLong" -> "(Ljava/lang/Object;J)V".equals(minsn.desc)
                            ? "(Ljava/lang/reflect/Field;Ljava/lang/Object;J)V"
                            : null;
                        case "setFloat" -> "(Ljava/lang/Object;F)V".equals(minsn.desc)
                            ? "(Ljava/lang/reflect/Field;Ljava/lang/Object;F)V"
                            : null;
                        case "setDouble" -> "(Ljava/lang/Object;D)V".equals(minsn.desc)
                            ? "(Ljava/lang/reflect/Field;Ljava/lang/Object;D)V"
                            : null;
                        default -> null;
                    };
                    if (newDesc != null) {
                        minsn.setOpcode(INVOKESTATIC);
                        minsn.owner = HELPER_OWNER;
                        minsn.desc = newDesc;
                        minsn.itf = false;
                        modified = true;
                    }
                } else if ("java/lang/invoke/MethodHandles$Lookup".equals(minsn.owner)
                    && "unreflectSetter".equals(minsn.name)
                    && "(Ljava/lang/reflect/Field;)Ljava/lang/invoke/MethodHandle;".equals(minsn.desc)) {
                    minsn.setOpcode(INVOKESTATIC);
                    minsn.owner = HELPER_OWNER;
                    minsn.desc = "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/reflect/Field;)Ljava/lang/invoke/MethodHandle;";
                    minsn.itf = false;
                    modified = true;
                }
            }
        }
        return modified;
    }
}
