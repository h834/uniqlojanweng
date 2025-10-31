package androidx.media3.exoplayer.audio;

import a2.f;
import ag.x;
import android.media.AudioDeviceInfo;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.i;
import androidx.media3.common.o;
import i2.i0;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface AudioSink {

    /* loaded from: classes.dex */
    public static final class InitializationException extends Exception {

        /* renamed from: a, reason: collision with root package name */
        public final int f4404a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f4405b;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public InitializationException(int i10, int i11, int i12, int i13, i iVar, boolean z10, RuntimeException runtimeException) {
            super(r5.toString(), runtimeException);
            String str;
            StringBuilder j10 = androidx.activity.b.j("AudioTrack init failed ", i10, " Config(", i11, ", ");
            j10.append(i12);
            j10.append(", ");
            j10.append(i13);
            j10.append(") ");
            j10.append(iVar);
            if (z10) {
                str = " (recoverable)";
            } else {
                str = "";
            }
            j10.append(str);
            this.f4404a = i10;
            this.f4405b = z10;
        }
    }

    /* loaded from: classes.dex */
    public static final class UnexpectedDiscontinuityException extends Exception {
        public UnexpectedDiscontinuityException(long j10, long j11) {
            super("Unexpected audio track timestamp discontinuity: expected " + j11 + ", got " + j10);
        }
    }

    /* loaded from: classes.dex */
    public static final class WriteException extends Exception {

        /* renamed from: a, reason: collision with root package name */
        public final int f4406a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f4407b;

        /* renamed from: c, reason: collision with root package name */
        public final i f4408c;

        public WriteException(int i10, i iVar, boolean z10) {
            super(x.f("AudioTrack write failed: ", i10));
            this.f4407b = z10;
            this.f4406a = i10;
            this.f4408c = iVar;
        }
    }

    /* loaded from: classes.dex */
    public interface a {
    }

    void a(o oVar);

    void b();

    boolean c();

    o d();

    boolean e(i iVar);

    void f();

    void flush();

    void g(androidx.media3.common.b bVar);

    void h();

    boolean i();

    void j(int i10);

    long k(boolean z10);

    void l();

    void m(i iVar, int[] iArr);

    void n(f fVar);

    void o();

    void p(float f10);

    void q();

    int r(i iVar);

    void reset();

    boolean s(ByteBuffer byteBuffer, long j10, int i10);

    void t(boolean z10);

    /* loaded from: classes.dex */
    public static final class ConfigurationException extends Exception {

        /* renamed from: a, reason: collision with root package name */
        public final i f4403a;

        public ConfigurationException(AudioProcessor.UnhandledAudioFormatException unhandledAudioFormatException, i iVar) {
            super(unhandledAudioFormatException);
            this.f4403a = iVar;
        }

        public ConfigurationException(String str, i iVar) {
            super(str);
            this.f4403a = iVar;
        }
    }

    default void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
    }

    default void u(i0 i0Var) {
    }
}
