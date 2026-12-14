package me.eigenraven.lwjgl3ify.redirects;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Objects;

import sun.misc.Unsafe;

@SuppressWarnings("unused")
public final class FinalFieldHelper {

    public static int dummyModifiers = 0;
    public static final Field DUMMY_MODIFIERS_FIELD;
    private static final Unsafe UNSAFE;
    private static final MethodHandle MH_SET_STATIC;
    private static final MethodHandle MH_SET_INSTANCE;

    static {
        try {
            final Field theUnsafe = Unsafe.class.getDeclaredField("theUnsafe");
            theUnsafe.setAccessible(true);
            UNSAFE = (Unsafe) theUnsafe.get(null);

            DUMMY_MODIFIERS_FIELD = FinalFieldHelper.class.getDeclaredField("dummyModifiers");
            DUMMY_MODIFIERS_FIELD.setAccessible(true);

            final MethodHandles.Lookup lookup = MethodHandles.lookup();
            MH_SET_STATIC = lookup.findStatic(
                FinalFieldHelper.class,
                "setStaticViaUnsafe",
                MethodType.methodType(void.class, Field.class, Object.class));
            MH_SET_INSTANCE = lookup.findStatic(
                FinalFieldHelper.class,
                "setViaUnsafe",
                MethodType.methodType(void.class, Field.class, Object.class, Object.class));
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private FinalFieldHelper() {}

    public static Field getDeclaredField(Class<?> clazz, String name) throws NoSuchFieldException, SecurityException {
        if (clazz == Field.class && "modifiers".equals(name)) {
            return DUMMY_MODIFIERS_FIELD;
        }
        try {
            return clazz.getDeclaredField(name);
        } catch (NoSuchFieldException e) {
            // Gson 2.10+ split ReflectiveTypeAdapterFactory$Adapter into Adapter (which declares boundFields)
            // and subclasses such as FieldReflectionAdapter; legacy 1.12 mods (e.g. Dropt) query getClass().getDeclaredField("boundFields").
            if ("boundFields".equals(name)
                && clazz != null
                && clazz.getSuperclass() != null
                && clazz.getName().startsWith("com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$")) {
                return clazz.getSuperclass().getDeclaredField(name);
            }
            throw e;
        }
    }

    public static void set(Field f, Object obj, Object value) throws IllegalArgumentException, IllegalAccessException {
        if (f == DUMMY_MODIFIERS_FIELD) {
            return;
        }
        if ((f.getModifiers() & Modifier.FINAL) == 0) {
            f.set(obj, value);
            return;
        }
        try {
            f.set(obj, value);
        } catch (IllegalAccessException e) {
            if (!f.isAccessible()) {
                throw e;
            }
            setViaUnsafe(f, obj, value);
        }
    }

    public static void setInt(Field f, Object obj, int i) throws IllegalArgumentException, IllegalAccessException {
        if (f == DUMMY_MODIFIERS_FIELD) {
            return;
        }
        if ((f.getModifiers() & Modifier.FINAL) == 0) {
            f.setInt(obj, i);
            return;
        }
        try {
            f.setInt(obj, i);
        } catch (IllegalAccessException e) {
            if (!f.isAccessible()) {
                throw e;
            }
            setViaUnsafe(f, obj, Integer.valueOf(i));
        }
    }

    public static void setBoolean(Field f, Object obj, boolean z)
        throws IllegalArgumentException, IllegalAccessException {
        if (f == DUMMY_MODIFIERS_FIELD) {
            return;
        }
        if ((f.getModifiers() & Modifier.FINAL) == 0) {
            f.setBoolean(obj, z);
            return;
        }
        try {
            f.setBoolean(obj, z);
        } catch (IllegalAccessException e) {
            if (!f.isAccessible()) {
                throw e;
            }
            setViaUnsafe(f, obj, Boolean.valueOf(z));
        }
    }

    public static void setByte(Field f, Object obj, byte b) throws IllegalArgumentException, IllegalAccessException {
        if (f == DUMMY_MODIFIERS_FIELD) {
            return;
        }
        if ((f.getModifiers() & Modifier.FINAL) == 0) {
            f.setByte(obj, b);
            return;
        }
        try {
            f.setByte(obj, b);
        } catch (IllegalAccessException e) {
            if (!f.isAccessible()) {
                throw e;
            }
            setViaUnsafe(f, obj, Byte.valueOf(b));
        }
    }

    public static void setChar(Field f, Object obj, char c) throws IllegalArgumentException, IllegalAccessException {
        if (f == DUMMY_MODIFIERS_FIELD) {
            return;
        }
        if ((f.getModifiers() & Modifier.FINAL) == 0) {
            f.setChar(obj, c);
            return;
        }
        try {
            f.setChar(obj, c);
        } catch (IllegalAccessException e) {
            if (!f.isAccessible()) {
                throw e;
            }
            setViaUnsafe(f, obj, Character.valueOf(c));
        }
    }

    public static void setShort(Field f, Object obj, short s) throws IllegalArgumentException, IllegalAccessException {
        if (f == DUMMY_MODIFIERS_FIELD) {
            return;
        }
        if ((f.getModifiers() & Modifier.FINAL) == 0) {
            f.setShort(obj, s);
            return;
        }
        try {
            f.setShort(obj, s);
        } catch (IllegalAccessException e) {
            if (!f.isAccessible()) {
                throw e;
            }
            setViaUnsafe(f, obj, Short.valueOf(s));
        }
    }

    public static void setLong(Field f, Object obj, long l) throws IllegalArgumentException, IllegalAccessException {
        if (f == DUMMY_MODIFIERS_FIELD) {
            return;
        }
        if ((f.getModifiers() & Modifier.FINAL) == 0) {
            f.setLong(obj, l);
            return;
        }
        try {
            f.setLong(obj, l);
        } catch (IllegalAccessException e) {
            if (!f.isAccessible()) {
                throw e;
            }
            setViaUnsafe(f, obj, Long.valueOf(l));
        }
    }

    public static void setFloat(Field f, Object obj, float fl) throws IllegalArgumentException, IllegalAccessException {
        if (f == DUMMY_MODIFIERS_FIELD) {
            return;
        }
        if ((f.getModifiers() & Modifier.FINAL) == 0) {
            f.setFloat(obj, fl);
            return;
        }
        try {
            f.setFloat(obj, fl);
        } catch (IllegalAccessException e) {
            if (!f.isAccessible()) {
                throw e;
            }
            setViaUnsafe(f, obj, Float.valueOf(fl));
        }
    }

    public static void setDouble(Field f, Object obj, double d)
        throws IllegalArgumentException, IllegalAccessException {
        if (f == DUMMY_MODIFIERS_FIELD) {
            return;
        }
        if ((f.getModifiers() & Modifier.FINAL) == 0) {
            f.setDouble(obj, d);
            return;
        }
        try {
            f.setDouble(obj, d);
        } catch (IllegalAccessException e) {
            if (!f.isAccessible()) {
                throw e;
            }
            setViaUnsafe(f, obj, Double.valueOf(d));
        }
    }

    public static MethodHandle unreflectSetter(MethodHandles.Lookup lookup, Field f) throws IllegalAccessException {
        try {
            return lookup.unreflectSetter(f);
        } catch (IllegalAccessException e) {
            if ((f.getModifiers() & Modifier.FINAL) == 0 || !f.isAccessible()) {
                throw e;
            }
            if (Modifier.isStatic(f.getModifiers())) {
                return MethodHandles.insertArguments(MH_SET_STATIC, 0, f)
                    .asType(MethodType.methodType(void.class, f.getType()));
            } else {
                return MethodHandles.insertArguments(MH_SET_INSTANCE, 0, f)
                    .asType(MethodType.methodType(void.class, f.getDeclaringClass(), f.getType()));
            }
        }
    }

    private static void setStaticViaUnsafe(Field f, Object value) {
        setViaUnsafe(f, null, value);
    }

    public static void setViaUnsafe(Field f, Object obj, Object value) {
        final boolean isStatic = Modifier.isStatic(f.getModifiers());
        final Object base;
        final long offset;
        if (isStatic) {
            final Class<?> decl = f.getDeclaringClass();
            try {
                Class.forName(decl.getName(), true, decl.getClassLoader());
            } catch (ClassNotFoundException ignored) {}
            base = UNSAFE.staticFieldBase(f);
            offset = UNSAFE.staticFieldOffset(f);
        } else {
            Objects.requireNonNull(obj, "Cannot set instance field on null target: " + f);
            if (!f.getDeclaringClass()
                .isInstance(obj)) {
                throw new IllegalArgumentException(
                    "Object of type " + obj.getClass()
                        .getName() + " is not an instance of " + f.getDeclaringClass().getName());
            }
            base = obj;
            offset = UNSAFE.objectFieldOffset(f);
        }

        final Class<?> ft = f.getType();
        if (!ft.isPrimitive()) {
            if (value != null && !ft.isInstance(value)) {
                throw new IllegalArgumentException(
                    "Can not set " + ft.getName() + " field " + f + " to " + value.getClass().getName());
            }
            UNSAFE.putObject(base, offset, value);
        } else if (ft == int.class) {
            UNSAFE.putInt(base, offset, ((Number) value).intValue());
        } else if (ft == boolean.class) {
            UNSAFE.putBoolean(base, offset, (Boolean) value);
        } else if (ft == long.class) {
            UNSAFE.putLong(base, offset, ((Number) value).longValue());
        } else if (ft == float.class) {
            UNSAFE.putFloat(base, offset, ((Number) value).floatValue());
        } else if (ft == double.class) {
            UNSAFE.putDouble(base, offset, ((Number) value).doubleValue());
        } else if (ft == byte.class) {
            UNSAFE.putByte(base, offset, ((Number) value).byteValue());
        } else if (ft == short.class) {
            UNSAFE.putShort(base, offset, ((Number) value).shortValue());
        } else if (ft == char.class) {
            UNSAFE.putChar(base, offset, (Character) value);
        }
    }
}
