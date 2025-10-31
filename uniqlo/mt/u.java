package mt;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Options.kt */
/* loaded from: classes2.dex */
public final class u extends zr.c<k> implements RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f23764d = 0;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final k[] f23765b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final int[] f23766c;

    /* compiled from: Options.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public static void a(long j10, g gVar, int i10, ArrayList arrayList, int i11, int i12, ArrayList arrayList2) {
            boolean z10;
            int i13;
            int i14;
            boolean z11;
            int i15;
            int i16;
            g gVar2;
            long j11;
            boolean z12;
            int i17 = i10;
            if (i11 < i12) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                for (int i18 = i11; i18 < i12; i18++) {
                    if (((k) arrayList.get(i18)).i() >= i17) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (!z12) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                }
                k kVar = (k) arrayList.get(i11);
                k kVar2 = (k) arrayList.get(i12 - 1);
                int i19 = -1;
                if (i17 == kVar.i()) {
                    int intValue = ((Number) arrayList2.get(i11)).intValue();
                    int i20 = i11 + 1;
                    k kVar3 = (k) arrayList.get(i20);
                    i13 = i20;
                    i14 = intValue;
                    kVar = kVar3;
                } else {
                    i13 = i11;
                    i14 = -1;
                }
                if (kVar.m(i17) != kVar2.m(i17)) {
                    int i21 = 1;
                    for (int i22 = i13 + 1; i22 < i12; i22++) {
                        if (((k) arrayList.get(i22 - 1)).m(i17) != ((k) arrayList.get(i22)).m(i17)) {
                            i21++;
                        }
                    }
                    long j12 = 4;
                    long j13 = (i21 * 2) + (gVar.f23741b / j12) + j10 + 2;
                    gVar.Q0(i21);
                    gVar.Q0(i14);
                    for (int i23 = i13; i23 < i12; i23++) {
                        int m4 = ((k) arrayList.get(i23)).m(i17);
                        if (i23 == i13 || m4 != ((k) arrayList.get(i23 - 1)).m(i17)) {
                            gVar.Q0(m4 & 255);
                        }
                    }
                    g gVar3 = new g();
                    while (i13 < i12) {
                        byte m7 = ((k) arrayList.get(i13)).m(i17);
                        int i24 = i13 + 1;
                        int i25 = i24;
                        while (true) {
                            if (i25 < i12) {
                                if (m7 != ((k) arrayList.get(i25)).m(i17)) {
                                    i15 = i25;
                                    break;
                                }
                                i25++;
                            } else {
                                i15 = i12;
                                break;
                            }
                        }
                        if (i24 == i15 && i17 + 1 == ((k) arrayList.get(i13)).i()) {
                            gVar.Q0(((Number) arrayList2.get(i13)).intValue());
                            i16 = i15;
                            gVar2 = gVar3;
                            j11 = j12;
                        } else {
                            gVar.Q0(((int) ((gVar3.f23741b / j12) + j13)) * i19);
                            i16 = i15;
                            gVar2 = gVar3;
                            j11 = j12;
                            a(j13, gVar3, i17 + 1, arrayList, i13, i16, arrayList2);
                        }
                        gVar3 = gVar2;
                        i13 = i16;
                        j12 = j11;
                        i19 = -1;
                    }
                    gVar.T(gVar3);
                    return;
                }
                int min = Math.min(kVar.i(), kVar2.i());
                int i26 = 0;
                for (int i27 = i17; i27 < min && kVar.m(i27) == kVar2.m(i27); i27++) {
                    i26++;
                }
                long j14 = 4;
                long j15 = (gVar.f23741b / j14) + j10 + 2 + i26 + 1;
                gVar.Q0(-i26);
                gVar.Q0(i14);
                int i28 = i17 + i26;
                while (i17 < i28) {
                    gVar.Q0(kVar.m(i17) & 255);
                    i17++;
                }
                if (i13 + 1 == i12) {
                    if (i28 == ((k) arrayList.get(i13)).i()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        gVar.Q0(((Number) arrayList2.get(i13)).intValue());
                        return;
                    }
                    throw new IllegalStateException("Check failed.".toString());
                }
                g gVar4 = new g();
                gVar.Q0(((int) ((gVar4.f23741b / j14) + j15)) * (-1));
                a(j15, gVar4, i28, arrayList, i13, i12, arrayList2);
                gVar.T(gVar4);
                return;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        /* JADX WARN: Code restructure failed: missing block: B:73:0x0158, code lost:
        
            continue;
         */
        @NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static u b(@NotNull k... byteStrings) {
            boolean z10;
            boolean z11;
            boolean z12;
            int i10;
            Intrinsics.checkNotNullParameter(byteStrings, "byteStrings");
            int i11 = 0;
            if (byteStrings.length == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return new u(new k[0], new int[]{0, -1});
            }
            Intrinsics.checkNotNullParameter(byteStrings, "<this>");
            Intrinsics.checkNotNullParameter(byteStrings, "<this>");
            ArrayList arrayList = new ArrayList(new zr.g(byteStrings, false));
            Intrinsics.checkNotNullParameter(arrayList, "<this>");
            if (arrayList.size() > 1) {
                Collections.sort(arrayList);
            }
            ArrayList arrayList2 = new ArrayList(byteStrings.length);
            for (k kVar : byteStrings) {
                arrayList2.add(-1);
            }
            Integer[] numArr = (Integer[]) arrayList2.toArray(new Integer[0]);
            ArrayList f10 = zr.p.f(Arrays.copyOf(numArr, numArr.length));
            int length = byteStrings.length;
            int i12 = 0;
            int i13 = 0;
            while (i12 < length) {
                k kVar2 = byteStrings[i12];
                int i14 = i13 + 1;
                int size = arrayList.size();
                Intrinsics.checkNotNullParameter(arrayList, "<this>");
                int size2 = arrayList.size();
                if (size >= 0) {
                    if (size <= size2) {
                        int i15 = size - 1;
                        int i16 = 0;
                        while (true) {
                            if (i16 <= i15) {
                                i10 = (i16 + i15) >>> 1;
                                int a10 = bs.a.a((Comparable) arrayList.get(i10), kVar2);
                                if (a10 < 0) {
                                    i16 = i10 + 1;
                                } else if (a10 > 0) {
                                    i15 = i10 - 1;
                                }
                            } else {
                                i10 = -(i16 + 1);
                                break;
                            }
                        }
                        f10.set(i10, Integer.valueOf(i13));
                        i12++;
                        i13 = i14;
                    } else {
                        throw new IndexOutOfBoundsException("toIndex (" + size + ") is greater than size (" + size2 + ").");
                    }
                } else {
                    throw new IllegalArgumentException(androidx.activity.b.c("fromIndex (0) is greater than toIndex (", size, ")."));
                }
            }
            if (((k) arrayList.get(0)).i() > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                int i17 = 0;
                while (i17 < arrayList.size()) {
                    k prefix = (k) arrayList.get(i17);
                    int i18 = i17 + 1;
                    int i19 = i18;
                    while (i19 < arrayList.size()) {
                        k kVar3 = (k) arrayList.get(i19);
                        kVar3.getClass();
                        Intrinsics.checkNotNullParameter(prefix, "prefix");
                        if (kVar3.p(prefix, prefix.i())) {
                            if (kVar3.i() != prefix.i()) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                if (((Number) f10.get(i19)).intValue() > ((Number) f10.get(i17)).intValue()) {
                                    arrayList.remove(i19);
                                    f10.remove(i19);
                                } else {
                                    i19++;
                                }
                            } else {
                                throw new IllegalArgumentException(("duplicate option: " + kVar3).toString());
                            }
                        }
                    }
                    i17 = i18;
                }
                g gVar = new g();
                a(0L, gVar, 0, arrayList, 0, arrayList.size(), f10);
                int[] iArr = new int[(int) (gVar.f23741b / 4)];
                while (!gVar.z()) {
                    iArr[i11] = gVar.readInt();
                    i11++;
                }
                Object[] copyOf = Arrays.copyOf(byteStrings, byteStrings.length);
                Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, size)");
                return new u((k[]) copyOf, iArr);
            }
            throw new IllegalArgumentException("the empty byte string is not a supported option".toString());
        }
    }

    public u(k[] kVarArr, int[] iArr) {
        this.f23765b = kVarArr;
        this.f23766c = iArr;
    }

    @Override // zr.a
    public final int a() {
        return this.f23765b.length;
    }

    @Override // zr.a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        return super.contains((k) obj);
    }

    @Override // zr.c, java.util.List
    public final Object get(int i10) {
        return this.f23765b[i10];
    }

    @Override // zr.c, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof k)) {
            return -1;
        }
        return super.indexOf((k) obj);
    }

    @Override // zr.c, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof k)) {
            return -1;
        }
        return super.lastIndexOf((k) obj);
    }
}
