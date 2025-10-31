package j2;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.util.Pair;
import d2.y;
import java.util.Arrays;
import xd.o0;
import xd.t;
import xd.u;
import xd.x;
import xd.z0;

/* compiled from: AudioCapabilities.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: c, reason: collision with root package name */
    public static final a f17673c = new a(new int[]{2}, 8);

    /* renamed from: d, reason: collision with root package name */
    public static final a f17674d = new a(new int[]{2, 5, 6}, 8);

    /* renamed from: e, reason: collision with root package name */
    public static final o0 f17675e;

    /* renamed from: a, reason: collision with root package name */
    public final int[] f17676a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17677b;

    /* compiled from: AudioCapabilities.java */
    /* renamed from: j2.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0251a {

        /* renamed from: a, reason: collision with root package name */
        public static final AudioAttributes f17678a = new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build();

        /* JADX WARN: Multi-variable type inference failed */
        public static int[] a() {
            boolean isDirectPlaybackSupported;
            t.b bVar = t.f35504b;
            t.a aVar = new t.a();
            o0 o0Var = a.f17675e;
            x xVar = o0Var.f35512b;
            if (xVar == null) {
                xVar = o0Var.f();
                o0Var.f35512b = xVar;
            }
            z0 it = xVar.iterator();
            while (it.hasNext()) {
                int intValue = ((Integer) it.next()).intValue();
                isDirectPlaybackSupported = AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(intValue).setSampleRate(48000).build(), f17678a);
                if (isDirectPlaybackSupported) {
                    aVar.b(Integer.valueOf(intValue));
                }
            }
            aVar.b(2);
            return ae.a.d(aVar.e());
        }

        public static int b(int i10, int i11) {
            boolean isDirectPlaybackSupported;
            for (int i12 = 8; i12 > 0; i12--) {
                isDirectPlaybackSupported = AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i10).setSampleRate(i11).setChannelMask(y.n(i12)).build(), f17678a);
                if (isDirectPlaybackSupported) {
                    return i12;
                }
            }
            return 0;
        }
    }

    static {
        u.a aVar = new u.a(4);
        aVar.b(5, 6);
        aVar.b(17, 6);
        aVar.b(7, 6);
        aVar.b(18, 6);
        aVar.b(6, 8);
        aVar.b(8, 8);
        aVar.b(14, 8);
        f17675e = aVar.a();
    }

    public a(int[] iArr, int i10) {
        if (iArr != null) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            this.f17676a = copyOf;
            Arrays.sort(copyOf);
        } else {
            this.f17676a = new int[0];
        }
        this.f17677b = i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0093, code lost:
    
        if (r10 != 5) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair<Integer, Integer> a(androidx.media3.common.i iVar) {
        boolean z10;
        boolean z11;
        int intValue;
        int n10;
        boolean z12;
        String str = iVar.f3973t;
        str.getClass();
        int d5 = a2.n.d(str, iVar.f3970q);
        Integer valueOf = Integer.valueOf(d5);
        o0 o0Var = f17675e;
        if (!o0Var.containsKey(valueOf)) {
            return null;
        }
        int[] iArr = this.f17676a;
        int i10 = 6;
        if (d5 == 18) {
            if (Arrays.binarySearch(iArr, 18) >= 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (!z12) {
                d5 = 6;
                if (Arrays.binarySearch(iArr, d5) < 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    return null;
                }
                int i11 = iVar.G;
                if (i11 != -1 && d5 != 18) {
                    if (i11 > this.f17677b) {
                        return null;
                    }
                } else {
                    int i12 = iVar.H;
                    if (i12 == -1) {
                        i12 = 48000;
                    }
                    if (y.f11361a >= 29) {
                        intValue = C0251a.b(d5, i12);
                    } else {
                        Integer num = (Integer) o0Var.getOrDefault(Integer.valueOf(d5), 0);
                        num.getClass();
                        intValue = num.intValue();
                    }
                    i11 = intValue;
                }
                int i13 = y.f11361a;
                if (i13 <= 28) {
                    if (i11 == 7) {
                        i10 = 8;
                    } else if (i11 != 3) {
                        if (i11 != 4) {
                        }
                    }
                    if (i13 <= 26 && "fugu".equals(y.f11362b) && i10 == 1) {
                        i10 = 2;
                    }
                    n10 = y.n(i10);
                    if (n10 != 0) {
                        return null;
                    }
                    return Pair.create(Integer.valueOf(d5), Integer.valueOf(n10));
                }
                i10 = i11;
                if (i13 <= 26) {
                    i10 = 2;
                }
                n10 = y.n(i10);
                if (n10 != 0) {
                }
            }
        }
        if (d5 == 8) {
            if (Arrays.binarySearch(iArr, 8) >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                d5 = 7;
            }
        }
        if (Arrays.binarySearch(iArr, d5) < 0) {
        }
        if (z11) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Arrays.equals(this.f17676a, aVar.f17676a) && this.f17677b == aVar.f17677b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.f17676a) * 31) + this.f17677b;
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f17677b + ", supportedEncodings=" + Arrays.toString(this.f17676a) + "]";
    }
}
