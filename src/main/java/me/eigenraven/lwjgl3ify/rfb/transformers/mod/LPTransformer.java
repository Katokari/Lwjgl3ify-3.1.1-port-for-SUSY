package me.eigenraven.lwjgl3ify.rfb.transformers.mod;

import java.util.jar.Manifest;

import org.intellij.lang.annotations.Pattern;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.*;

import com.gtnewhorizons.retrofuturabootstrap.api.ClassNodeHandle;
import com.gtnewhorizons.retrofuturabootstrap.api.ExtensibleClassLoader;
import com.gtnewhorizons.retrofuturabootstrap.api.RfbClassTransformer;

public class LPTransformer implements RfbClassTransformer {

    @Pattern("[a-z0-9-]+")
    @Override
    public @NotNull String id() {
        return "lp-transformer";
    }

    @Override
    public boolean shouldTransformClass(@NotNull ExtensibleClassLoader classLoader, @NotNull Context context,
        @Nullable Manifest manifest, @NotNull String className, @NotNull ClassNodeHandle classNode) {
        return className.equals("logisticspipes.asm.td.ClassRenderDuctItemsHandler");
    }

    @Override
    public boolean transformClassIfNeeded(@NotNull ExtensibleClassLoader classLoader, @NotNull Context context,
        @Nullable Manifest manifest, @NotNull String className, @NotNull ClassNodeHandle classNode) {
        ClassNode node = classNode.getNode();
        boolean modified = false;
        if (node != null) {
            for (MethodNode methodNode : node.methods) {
                if (methodNode.name.equals("handleRenderDuctItemsClass")) {
                    for (AbstractInsnNode abstractInsnNode : methodNode.instructions) {
                        if (abstractInsnNode instanceof InsnNode insnNode
                            && insnNode.getOpcode() == Opcodes.ICONST_1) {
                            methodNode.instructions.set(insnNode, new InsnNode(Opcodes.ICONST_0));
                            modified = true;
                            break;
                        }
                    }
                }
            }
        }
        return modified;
    }
}
