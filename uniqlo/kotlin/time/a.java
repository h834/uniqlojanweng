package kotlin.time;

import com.facebook.stetho.websocket.CloseCodes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import org.jetbrains.annotations.NotNull;

/* compiled from: Duration.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a implements Comparable<a> {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final C0281a f21848b = new C0281a(null);

    /* renamed from: c, reason: collision with root package name */
    public static final long f21849c;

    /* renamed from: d, reason: collision with root package name */
    public static final long f21850d;

    /* renamed from: a, reason: collision with root package name */
    public final long f21851a;

    /* compiled from: Duration.kt */
    @Metadata
    /* renamed from: kotlin.time.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0281a {
        public C0281a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        int i10 = vs.a.f33657a;
        f21849c = Long.MAX_VALUE;
        f21850d = -9223372036854775805L;
    }

    public static final void d(StringBuilder sb2, int i10, int i11, int i12, String str) {
        boolean z10;
        sb2.append(i10);
        if (i11 != 0) {
            sb2.append('.');
            String D = r.D(String.valueOf(i11), i12);
            int i13 = -1;
            int length = D.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i14 = length - 1;
                    if (D.charAt(length) != '0') {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        i13 = length;
                        break;
                    } else if (i14 < 0) {
                        break;
                    } else {
                        length = i14;
                    }
                }
            }
            int i15 = i13 + 1;
            if (i15 < 3) {
                sb2.append((CharSequence) D, 0, i15);
                Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
            } else {
                sb2.append((CharSequence) D, 0, ((i15 + 2) / 3) * 3);
                Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
            }
        }
        sb2.append(str);
    }

    public static final boolean e(long j10) {
        if (j10 != f21849c && j10 != f21850d) {
            return false;
        }
        return true;
    }

    public static final long h(long j10, @NotNull vs.b targetUnit) {
        vs.b sourceUnit;
        Intrinsics.checkNotNullParameter(targetUnit, "unit");
        if (j10 == f21849c) {
            return Long.MAX_VALUE;
        }
        if (j10 == f21850d) {
            return Long.MIN_VALUE;
        }
        boolean z10 = true;
        long j11 = j10 >> 1;
        if ((((int) j10) & 1) != 0) {
            z10 = false;
        }
        if (z10) {
            sourceUnit = vs.b.NANOSECONDS;
        } else {
            sourceUnit = vs.b.MILLISECONDS;
        }
        Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
        Intrinsics.checkNotNullParameter(targetUnit, "targetUnit");
        return targetUnit.getTimeUnit$kotlin_stdlib().convert(j11, sourceUnit.getTimeUnit$kotlin_stdlib());
    }

    @Override // java.lang.Comparable
    public final int compareTo(a aVar) {
        long j10 = aVar.f21851a;
        long j11 = this.f21851a;
        long j12 = j11 ^ j10;
        int i10 = 0;
        if (j12 >= 0 && (((int) j12) & 1) != 0) {
            int i11 = (((int) j11) & 1) - (((int) j10) & 1);
            if (j11 < 0) {
                i10 = 1;
            }
            if (i10 != 0) {
                return -i11;
            }
            return i11;
        }
        if (j11 < j10) {
            i10 = -1;
        } else if (j11 != j10) {
            i10 = 1;
        }
        return i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (this.f21851a != ((a) obj).f21851a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Long.hashCode(this.f21851a);
    }

    @NotNull
    public final String toString() {
        boolean z10;
        boolean z11;
        int h;
        int h10;
        int h11;
        boolean z12;
        long j10;
        int i10;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        int i11;
        long j11 = this.f21851a;
        if (j11 == 0) {
            return "0s";
        }
        if (j11 == f21849c) {
            return "Infinity";
        }
        if (j11 == f21850d) {
            return "-Infinity";
        }
        if (j11 < 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            sb2.append('-');
        }
        if (j11 < 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            j11 = (((int) j11) & 1) + ((-(j11 >> 1)) << 1);
            int i12 = vs.a.f33657a;
        }
        long h12 = h(j11, vs.b.DAYS);
        if (e(j11)) {
            h = 0;
        } else {
            h = (int) (h(j11, vs.b.HOURS) % 24);
        }
        if (e(j11)) {
            h10 = 0;
        } else {
            h10 = (int) (h(j11, vs.b.MINUTES) % 60);
        }
        if (e(j11)) {
            h11 = 0;
        } else {
            h11 = (int) (h(j11, vs.b.SECONDS) % 60);
        }
        if (e(j11)) {
            i10 = 0;
        } else {
            if ((((int) j11) & 1) == 1) {
                z12 = true;
            } else {
                z12 = false;
            }
            long j12 = j11 >> 1;
            if (z12) {
                j10 = (j12 % CloseCodes.NORMAL_CLOSURE) * 1000000;
            } else {
                j10 = j12 % 1000000000;
            }
            i10 = (int) j10;
        }
        if (h12 != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (h != 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (h10 != 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        if (h11 == 0 && i10 == 0) {
            z16 = false;
        } else {
            z16 = true;
        }
        if (z13) {
            sb2.append(h12);
            sb2.append('d');
            i11 = 1;
        } else {
            i11 = 0;
        }
        if (z14 || (z13 && (z15 || z16))) {
            int i13 = i11 + 1;
            if (i11 > 0) {
                sb2.append(' ');
            }
            sb2.append(h);
            sb2.append('h');
            i11 = i13;
        }
        if (z15 || (z16 && (z14 || z13))) {
            int i14 = i11 + 1;
            if (i11 > 0) {
                sb2.append(' ');
            }
            sb2.append(h10);
            sb2.append('m');
            i11 = i14;
        }
        if (z16) {
            int i15 = i11 + 1;
            if (i11 > 0) {
                sb2.append(' ');
            }
            if (h11 == 0 && !z13 && !z14 && !z15) {
                if (i10 >= 1000000) {
                    d(sb2, i10 / 1000000, i10 % 1000000, 6, "ms");
                } else if (i10 >= 1000) {
                    d(sb2, i10 / CloseCodes.NORMAL_CLOSURE, i10 % CloseCodes.NORMAL_CLOSURE, 3, "us");
                } else {
                    sb2.append(i10);
                    sb2.append("ns");
                }
            } else {
                d(sb2, h11, i10, 9, "s");
            }
            i11 = i15;
        }
        if (z10 && i11 > 1) {
            sb2.insert(1, '(').append(')');
        }
        String sb3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        return sb3;
    }
}
