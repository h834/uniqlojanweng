package u6;

import android.os.Build;
import android.util.Log;
import java.io.File;

/* compiled from: HardwareConfigState.java */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: e, reason: collision with root package name */
    public static final File f32198e = new File("/proc/self/fd");

    /* renamed from: f, reason: collision with root package name */
    public static volatile p f32199f;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f32200a;

    /* renamed from: b, reason: collision with root package name */
    public final int f32201b;

    /* renamed from: c, reason: collision with root package name */
    public int f32202c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f32203d = true;

    public p() {
        String str;
        String str2 = Build.MODEL;
        if (str2 != null && str2.length() >= 7) {
            String substring = str2.substring(0, 7);
            substring.getClass();
            switch (substring.hashCode()) {
                case -1398613787:
                    str = "SM-A520";
                    break;
                case -1398431166:
                    str = "SM-G930";
                    break;
                case -1398431161:
                    str = "SM-G935";
                    break;
                case -1398431073:
                    str = "SM-G960";
                    break;
                case -1398431068:
                    str = "SM-G965";
                    break;
                case -1398343746:
                    str = "SM-J720";
                    break;
                case -1398222624:
                    str = "SM-N935";
                    break;
            }
            substring.equals(str);
        }
        this.f32200a = true;
        this.f32201b = 20000;
    }

    public final boolean a(int i10, int i11, boolean z10, boolean z11) {
        boolean z12;
        boolean z13;
        if (!z10 || !this.f32200a || z11 || i10 < 0 || i11 < 0) {
            return false;
        }
        synchronized (this) {
            int i12 = this.f32202c + 1;
            this.f32202c = i12;
            if (i12 >= 50) {
                this.f32202c = 0;
                int length = f32198e.list().length;
                if (length < this.f32201b) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                this.f32203d = z13;
                if (!z13 && Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + this.f32201b);
                }
            }
            z12 = this.f32203d;
        }
        if (!z12) {
            return false;
        }
        return true;
    }
}
