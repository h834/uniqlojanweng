package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* compiled from: DiffUtil.java */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5741a = new a();

    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public class a implements Comparator<c> {
        @Override // java.util.Comparator
        public final int compare(c cVar, c cVar2) {
            return cVar.f5742a - cVar2.f5742a;
        }
    }

    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static abstract class b {
        public abstract boolean a(int i10, int i11);

        public abstract Object b(int i10, int i11);
    }

    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public final int f5742a;

        /* renamed from: b, reason: collision with root package name */
        public final int f5743b;

        /* renamed from: c, reason: collision with root package name */
        public final int f5744c;

        public c(int i10, int i11, int i12) {
            this.f5742a = i10;
            this.f5743b = i11;
            this.f5744c = i12;
        }
    }

    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public final List<c> f5745a;

        /* renamed from: b, reason: collision with root package name */
        public final int[] f5746b;

        /* renamed from: c, reason: collision with root package name */
        public final int[] f5747c;

        /* renamed from: d, reason: collision with root package name */
        public final b f5748d;

        /* renamed from: e, reason: collision with root package name */
        public final int f5749e;

        /* renamed from: f, reason: collision with root package name */
        public final int f5750f;

        /* renamed from: g, reason: collision with root package name */
        public final boolean f5751g;

        public d(gp.a aVar, ArrayList arrayList, int[] iArr, int[] iArr2, boolean z10) {
            c cVar;
            b bVar;
            int[] iArr3;
            int[] iArr4;
            int i10;
            c cVar2;
            int i11;
            int i12;
            int i13;
            this.f5745a = arrayList;
            this.f5746b = iArr;
            this.f5747c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f5748d = aVar;
            int i14 = aVar.f14948a;
            this.f5749e = i14;
            int i15 = aVar.f14949b;
            this.f5750f = i15;
            this.f5751g = z10;
            if (arrayList.isEmpty()) {
                cVar = null;
            } else {
                cVar = (c) arrayList.get(0);
            }
            if (cVar == null || cVar.f5742a != 0 || cVar.f5743b != 0) {
                arrayList.add(0, new c(0, 0, 0));
            }
            arrayList.add(new c(i14, i15, 0));
            Iterator it = arrayList.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                bVar = this.f5748d;
                iArr3 = this.f5747c;
                iArr4 = this.f5746b;
                if (!hasNext) {
                    break;
                }
                c cVar3 = (c) it.next();
                for (int i16 = 0; i16 < cVar3.f5744c; i16++) {
                    int i17 = cVar3.f5742a + i16;
                    int i18 = cVar3.f5743b + i16;
                    gp.a aVar2 = (gp.a) bVar;
                    if (gp.g.a(i18, aVar2.f14951d).r(gp.g.a(i17, aVar2.f14950c))) {
                        i13 = 1;
                    } else {
                        i13 = 2;
                    }
                    iArr4[i17] = (i18 << 4) | i13;
                    iArr3[i18] = (i17 << 4) | i13;
                }
            }
            if (this.f5751g) {
                Iterator it2 = arrayList.iterator();
                int i19 = 0;
                while (it2.hasNext()) {
                    c cVar4 = (c) it2.next();
                    while (true) {
                        i10 = cVar4.f5742a;
                        if (i19 < i10) {
                            if (iArr4[i19] == 0) {
                                int size = arrayList.size();
                                int i20 = 0;
                                int i21 = 0;
                                while (true) {
                                    if (i20 < size) {
                                        cVar2 = (c) arrayList.get(i20);
                                        while (true) {
                                            i11 = cVar2.f5743b;
                                            if (i21 < i11) {
                                                if (iArr3[i21] == 0 && bVar.a(i19, i21)) {
                                                    gp.a aVar3 = (gp.a) bVar;
                                                    if (gp.g.a(i21, aVar3.f14951d).r(gp.g.a(i19, aVar3.f14950c))) {
                                                        i12 = 8;
                                                    } else {
                                                        i12 = 4;
                                                    }
                                                    iArr4[i19] = (i21 << 4) | i12;
                                                    iArr3[i21] = i12 | (i19 << 4);
                                                } else {
                                                    i21++;
                                                }
                                            }
                                        }
                                    }
                                    i21 = cVar2.f5744c + i11;
                                    i20++;
                                }
                            }
                            i19++;
                        }
                    }
                    i19 = cVar4.f5744c + i10;
                }
            }
        }

        public static e b(ArrayDeque arrayDeque, int i10, boolean z10) {
            e eVar;
            Iterator it = arrayDeque.iterator();
            while (true) {
                if (it.hasNext()) {
                    eVar = (e) it.next();
                    if (eVar.f5752a == i10 && eVar.f5754c == z10) {
                        it.remove();
                        break;
                    }
                } else {
                    eVar = null;
                    break;
                }
            }
            while (it.hasNext()) {
                e eVar2 = (e) it.next();
                if (z10) {
                    eVar2.f5753b--;
                } else {
                    eVar2.f5753b++;
                }
            }
            return eVar;
        }

        public final void a(@NonNull s sVar) {
            androidx.recyclerview.widget.b bVar;
            int i10;
            int[] iArr;
            b bVar2;
            int i11;
            List<c> list;
            int i12;
            d dVar = this;
            if (sVar instanceof androidx.recyclerview.widget.b) {
                bVar = (androidx.recyclerview.widget.b) sVar;
            } else {
                bVar = new androidx.recyclerview.widget.b(sVar);
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            List<c> list2 = dVar.f5745a;
            int size = list2.size() - 1;
            int i13 = dVar.f5749e;
            int i14 = dVar.f5750f;
            int i15 = i13;
            while (size >= 0) {
                c cVar = list2.get(size);
                int i16 = cVar.f5742a;
                int i17 = cVar.f5744c;
                int i18 = i16 + i17;
                int i19 = cVar.f5743b;
                int i20 = i17 + i19;
                while (true) {
                    i10 = 0;
                    iArr = dVar.f5746b;
                    bVar2 = dVar.f5748d;
                    if (i15 <= i18) {
                        break;
                    }
                    i15--;
                    int i21 = iArr[i15];
                    if ((i21 & 12) != 0) {
                        list = list2;
                        int i22 = i21 >> 4;
                        e b9 = b(arrayDeque, i22, false);
                        if (b9 != null) {
                            i12 = i14;
                            int i23 = (i13 - b9.f5753b) - 1;
                            bVar.b(i15, i23);
                            if ((i21 & 4) != 0) {
                                bVar.a(bVar2.b(i15, i22), i23, 1);
                            }
                        } else {
                            i12 = i14;
                            arrayDeque.add(new e(i15, (i13 - i15) - 1, true));
                        }
                    } else {
                        list = list2;
                        i12 = i14;
                        bVar.d(i15, 1);
                        i13--;
                    }
                    list2 = list;
                    i14 = i12;
                }
                List<c> list3 = list2;
                while (i14 > i20) {
                    i14--;
                    int i24 = dVar.f5747c[i14];
                    if ((i24 & 12) != 0) {
                        int i25 = i24 >> 4;
                        e b10 = b(arrayDeque, i25, true);
                        if (b10 == null) {
                            arrayDeque.add(new e(i14, i13 - i15, false));
                            i11 = 0;
                        } else {
                            i11 = 0;
                            bVar.b((i13 - b10.f5753b) - 1, i15);
                            if ((i24 & 4) != 0) {
                                bVar.a(bVar2.b(i25, i14), i15, 1);
                            }
                        }
                    } else {
                        i11 = i10;
                        bVar.c(i15, 1);
                        i13++;
                    }
                    dVar = this;
                    i10 = i11;
                }
                i15 = cVar.f5742a;
                int i26 = i15;
                int i27 = i19;
                while (i10 < i17) {
                    if ((iArr[i26] & 15) == 2) {
                        bVar.a(bVar2.b(i26, i27), i26, 1);
                    }
                    i26++;
                    i27++;
                    i10++;
                }
                size--;
                dVar = this;
                i14 = i19;
                list2 = list3;
            }
            bVar.e();
        }
    }

    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a, reason: collision with root package name */
        public final int f5752a;

        /* renamed from: b, reason: collision with root package name */
        public int f5753b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f5754c;

        public e(int i10, int i11, boolean z10) {
            this.f5752a = i10;
            this.f5753b = i11;
            this.f5754c = z10;
        }
    }

    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a, reason: collision with root package name */
        public int f5755a;

        /* renamed from: b, reason: collision with root package name */
        public int f5756b;

        /* renamed from: c, reason: collision with root package name */
        public int f5757c;

        /* renamed from: d, reason: collision with root package name */
        public int f5758d;

        public f() {
        }

        public f(int i10, int i11) {
            this.f5755a = 0;
            this.f5756b = i10;
            this.f5757c = 0;
            this.f5758d = i11;
        }
    }

    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static class g {

        /* renamed from: a, reason: collision with root package name */
        public int f5759a;

        /* renamed from: b, reason: collision with root package name */
        public int f5760b;

        /* renamed from: c, reason: collision with root package name */
        public int f5761c;

        /* renamed from: d, reason: collision with root package name */
        public int f5762d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f5763e;

        public final int a() {
            return Math.min(this.f5761c - this.f5759a, this.f5762d - this.f5760b);
        }
    }

    @NonNull
    public static d a(@NonNull gp.a aVar, boolean z10) {
        ArrayList arrayList;
        ArrayList arrayList2;
        f fVar;
        g gVar;
        ArrayList arrayList3;
        f fVar2;
        f fVar3;
        boolean z11;
        c cVar;
        boolean z12;
        int i10;
        int i11;
        int i12;
        boolean z13;
        g gVar2;
        boolean z14;
        g gVar3;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i21 = aVar.f14948a;
        int i22 = aVar.f14949b;
        arrayList5.add(new f(i21, i22));
        int i23 = 1;
        int i24 = ((((i21 + i22) + 1) / 2) * 2) + 1;
        int[] iArr = new int[i24];
        int i25 = i24 / 2;
        int[] iArr2 = new int[i24];
        ArrayList arrayList6 = new ArrayList();
        while (!arrayList5.isEmpty()) {
            f fVar4 = (f) arrayList5.remove(arrayList5.size() - i23);
            int i26 = fVar4.f5756b;
            int i27 = fVar4.f5755a;
            int i28 = i26 - i27;
            if (i28 >= i23 && (i10 = fVar4.f5758d - fVar4.f5757c) >= i23) {
                int i29 = ((i10 + i28) + i23) / 2;
                int i30 = i23 + i25;
                iArr[i30] = i27;
                iArr2[i30] = i26;
                int i31 = 0;
                while (i31 < i29) {
                    if (Math.abs((fVar4.f5756b - fVar4.f5755a) - (fVar4.f5758d - fVar4.f5757c)) % 2 == i23) {
                        i11 = i23;
                    } else {
                        i11 = 0;
                    }
                    int i32 = (fVar4.f5756b - fVar4.f5755a) - (fVar4.f5758d - fVar4.f5757c);
                    int i33 = -i31;
                    int i34 = i33;
                    while (true) {
                        if (i34 <= i31) {
                            if (i34 != i33 && (i34 == i31 || iArr[i34 + 1 + i25] <= iArr[(i34 - 1) + i25])) {
                                i17 = iArr[(i34 - 1) + i25];
                                i18 = i17 + 1;
                            } else {
                                i17 = iArr[i34 + 1 + i25];
                                i18 = i17;
                            }
                            i12 = i29;
                            arrayList = arrayList5;
                            int i35 = ((i18 - fVar4.f5755a) + fVar4.f5757c) - i34;
                            if (i31 != 0 && i18 == i17) {
                                i19 = i35 - 1;
                            } else {
                                i19 = i35;
                            }
                            arrayList2 = arrayList6;
                            while (i18 < fVar4.f5756b && i35 < fVar4.f5758d && aVar.a(i18, i35)) {
                                i18++;
                                i35++;
                            }
                            iArr[i34 + i25] = i18;
                            if (i11 != 0) {
                                int i36 = i32 - i34;
                                i20 = i11;
                                if (i36 >= i33 + 1 && i36 <= i31 - 1 && iArr2[i36 + i25] <= i18) {
                                    gVar2 = new g();
                                    gVar2.f5759a = i17;
                                    gVar2.f5760b = i19;
                                    gVar2.f5761c = i18;
                                    gVar2.f5762d = i35;
                                    z13 = false;
                                    gVar2.f5763e = false;
                                    break;
                                }
                            } else {
                                i20 = i11;
                            }
                            i34 += 2;
                            i29 = i12;
                            arrayList5 = arrayList;
                            arrayList6 = arrayList2;
                            i11 = i20;
                        } else {
                            arrayList = arrayList5;
                            arrayList2 = arrayList6;
                            i12 = i29;
                            z13 = false;
                            gVar2 = null;
                            break;
                        }
                    }
                    if (gVar2 != null) {
                        gVar = gVar2;
                        fVar = fVar4;
                        break;
                    }
                    int i37 = (fVar4.f5756b - fVar4.f5755a) - (fVar4.f5758d - fVar4.f5757c);
                    if (i37 % 2 == 0) {
                        z14 = true;
                    } else {
                        z14 = z13;
                    }
                    int i38 = i33;
                    while (true) {
                        if (i38 <= i31) {
                            if (i38 != i33 && (i38 == i31 || iArr2[i38 + 1 + i25] >= iArr2[(i38 - 1) + i25])) {
                                i13 = iArr2[(i38 - 1) + i25];
                                i14 = i13 - 1;
                            } else {
                                i13 = iArr2[i38 + 1 + i25];
                                i14 = i13;
                            }
                            int i39 = fVar4.f5758d - ((fVar4.f5756b - i14) - i38);
                            if (i31 != 0 && i14 == i13) {
                                i15 = i39 + 1;
                            } else {
                                i15 = i39;
                            }
                            while (i14 > fVar4.f5755a && i39 > fVar4.f5757c) {
                                int i40 = i14 - 1;
                                fVar = fVar4;
                                int i41 = i39 - 1;
                                if (!aVar.a(i40, i41)) {
                                    break;
                                }
                                i14 = i40;
                                i39 = i41;
                                fVar4 = fVar;
                            }
                            fVar = fVar4;
                            iArr2[i38 + i25] = i14;
                            if (z14 && (i16 = i37 - i38) >= i33 && i16 <= i31 && iArr[i16 + i25] >= i14) {
                                gVar3 = new g();
                                gVar3.f5759a = i14;
                                gVar3.f5760b = i39;
                                gVar3.f5761c = i13;
                                gVar3.f5762d = i15;
                                gVar3.f5763e = true;
                                break;
                            }
                            i38 += 2;
                            fVar4 = fVar;
                        } else {
                            fVar = fVar4;
                            gVar3 = null;
                            break;
                        }
                    }
                    if (gVar3 != null) {
                        gVar = gVar3;
                        break;
                    }
                    i31++;
                    i29 = i12;
                    arrayList5 = arrayList;
                    arrayList6 = arrayList2;
                    fVar4 = fVar;
                    i23 = 1;
                }
            }
            arrayList = arrayList5;
            arrayList2 = arrayList6;
            fVar = fVar4;
            gVar = null;
            if (gVar != null) {
                if (gVar.a() > 0) {
                    int i42 = gVar.f5762d;
                    int i43 = gVar.f5760b;
                    int i44 = i42 - i43;
                    int i45 = gVar.f5761c;
                    int i46 = gVar.f5759a;
                    int i47 = i45 - i46;
                    if (i44 != i47) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        if (gVar.f5763e) {
                            cVar = new c(i46, i43, gVar.a());
                        } else {
                            if (i44 > i47) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                cVar = new c(i46, i43 + 1, gVar.a());
                            } else {
                                cVar = new c(i46 + 1, i43, gVar.a());
                            }
                        }
                    } else {
                        cVar = new c(i46, i43, i47);
                    }
                    arrayList4.add(cVar);
                }
                if (arrayList2.isEmpty()) {
                    fVar2 = new f();
                    arrayList6 = arrayList2;
                    fVar3 = fVar;
                    i23 = 1;
                } else {
                    i23 = 1;
                    arrayList6 = arrayList2;
                    fVar2 = (f) arrayList6.remove(arrayList2.size() - 1);
                    fVar3 = fVar;
                }
                fVar2.f5755a = fVar3.f5755a;
                fVar2.f5757c = fVar3.f5757c;
                fVar2.f5756b = gVar.f5759a;
                fVar2.f5758d = gVar.f5760b;
                arrayList3 = arrayList;
                arrayList3.add(fVar2);
                fVar3.f5756b = fVar3.f5756b;
                fVar3.f5758d = fVar3.f5758d;
                fVar3.f5755a = gVar.f5761c;
                fVar3.f5757c = gVar.f5762d;
                arrayList3.add(fVar3);
            } else {
                arrayList3 = arrayList;
                arrayList6 = arrayList2;
                i23 = 1;
                arrayList6.add(fVar);
            }
            arrayList5 = arrayList3;
        }
        Collections.sort(arrayList4, f5741a);
        return new d(aVar, arrayList4, iArr, iArr2, z10);
    }
}
