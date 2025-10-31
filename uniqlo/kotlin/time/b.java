package kotlin.time;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.e;
import kotlin.time.a;
import org.jetbrains.annotations.NotNull;
import vs.c;

/* compiled from: Duration.kt */
/* loaded from: classes2.dex */
public final class b {
    public static final long a(int i10, @NotNull vs.b unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (unit.compareTo(vs.b.SECONDS) <= 0) {
            long a10 = c.a(i10, unit, vs.b.NANOSECONDS) << 1;
            a.C0281a c0281a = a.f21848b;
            int i11 = vs.a.f33657a;
            return a10;
        }
        return b(i10, unit);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
    
        if (r6 > 4611686018427387903L) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long b(long j10, @NotNull vs.b sourceUnit) {
        boolean z10;
        Intrinsics.checkNotNullParameter(sourceUnit, "unit");
        vs.b bVar = vs.b.NANOSECONDS;
        long a10 = c.a(4611686018426999999L, bVar, sourceUnit);
        long j11 = -a10;
        e eVar = new e(j11, a10);
        if (j11 <= j10 && j10 <= eVar.f21812b) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            long a11 = c.a(j10, sourceUnit, bVar) << 1;
            a.C0281a c0281a = a.f21848b;
            int i10 = vs.a.f33657a;
            return a11;
        }
        vs.b targetUnit = vs.b.MILLISECONDS;
        Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
        Intrinsics.checkNotNullParameter(targetUnit, "targetUnit");
        long convert = targetUnit.getTimeUnit$kotlin_stdlib().convert(j10, sourceUnit.getTimeUnit$kotlin_stdlib());
        long j12 = -4611686018427387903L;
        if (convert >= -4611686018427387903L) {
            j12 = 4611686018427387903L;
        }
        convert = j12;
        long j13 = (convert << 1) + 1;
        a.C0281a c0281a2 = a.f21848b;
        int i11 = vs.a.f33657a;
        return j13;
    }
}
