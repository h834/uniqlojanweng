package up;

import java.nio.ByteBuffer;

/* compiled from: Utf8.java */
/* loaded from: classes2.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static e f32784a;

    /* compiled from: Utf8.java */
    /* loaded from: classes2.dex */
    public static class a {
        public static boolean a(byte b9) {
            if (b9 > -65) {
                return true;
            }
            return false;
        }
    }

    public abstract void a(CharSequence charSequence, ByteBuffer byteBuffer);

    public abstract int b(CharSequence charSequence);
}
