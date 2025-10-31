package androidx.media3.common.audio;

import androidx.activity.b;
import d2.y;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: classes.dex */
public interface AudioProcessor {

    /* renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f3900a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* loaded from: classes.dex */
    public static final class UnhandledAudioFormatException extends Exception {
        public UnhandledAudioFormatException(a aVar) {
            super("Unhandled format: " + aVar);
        }
    }

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: e, reason: collision with root package name */
        public static final a f3901e = new a(-1, -1, -1);

        /* renamed from: a, reason: collision with root package name */
        public final int f3902a;

        /* renamed from: b, reason: collision with root package name */
        public final int f3903b;

        /* renamed from: c, reason: collision with root package name */
        public final int f3904c;

        /* renamed from: d, reason: collision with root package name */
        public final int f3905d;

        public a(int i10, int i11, int i12) {
            int i13;
            this.f3902a = i10;
            this.f3903b = i11;
            this.f3904c = i12;
            if (y.H(i12)) {
                i13 = y.w(i12, i11);
            } else {
                i13 = -1;
            }
            this.f3905d = i13;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f3902a == aVar.f3902a && this.f3903b == aVar.f3903b && this.f3904c == aVar.f3904c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3902a), Integer.valueOf(this.f3903b), Integer.valueOf(this.f3904c)});
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("AudioFormat[sampleRate=");
            sb2.append(this.f3902a);
            sb2.append(", channelCount=");
            sb2.append(this.f3903b);
            sb2.append(", encoding=");
            return b.g(sb2, this.f3904c, ']');
        }
    }

    boolean c();

    ByteBuffer d();

    void e(ByteBuffer byteBuffer);

    void f();

    void flush();

    a g(a aVar);

    boolean isActive();

    void reset();
}
