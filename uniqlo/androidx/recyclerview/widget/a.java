package androidx.recyclerview.widget;

import androidx.recyclerview.widget.t;
import java.util.ArrayList;

/* compiled from: AdapterHelper.java */
/* loaded from: classes.dex */
public final class a implements t.a {

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC0056a f5652d;

    /* renamed from: a, reason: collision with root package name */
    public final u0.e f5649a = new u0.e(30);

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList<b> f5650b = new ArrayList<>();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList<b> f5651c = new ArrayList<>();

    /* renamed from: f, reason: collision with root package name */
    public int f5654f = 0;

    /* renamed from: e, reason: collision with root package name */
    public final t f5653e = new t(this);

    /* compiled from: AdapterHelper.java */
    /* renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0056a {
    }

    /* compiled from: AdapterHelper.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public int f5655a;

        /* renamed from: b, reason: collision with root package name */
        public int f5656b;

        /* renamed from: c, reason: collision with root package name */
        public Object f5657c;

        /* renamed from: d, reason: collision with root package name */
        public int f5658d;

        public b(Object obj, int i10, int i11, int i12) {
            this.f5655a = i10;
            this.f5656b = i11;
            this.f5658d = i12;
            this.f5657c = obj;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i10 = this.f5655a;
            if (i10 != bVar.f5655a) {
                return false;
            }
            if (i10 == 8 && Math.abs(this.f5658d - this.f5656b) == 1 && this.f5658d == bVar.f5656b && this.f5656b == bVar.f5658d) {
                return true;
            }
            if (this.f5658d != bVar.f5658d || this.f5656b != bVar.f5656b) {
                return false;
            }
            Object obj2 = this.f5657c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f5657c)) {
                    return false;
                }
            } else if (bVar.f5657c != null) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return (((this.f5655a * 31) + this.f5656b) * 31) + this.f5658d;
        }

        public final String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append("[");
            int i10 = this.f5655a;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 4) {
                        if (i10 != 8) {
                            str = "??";
                        } else {
                            str = "mv";
                        }
                    } else {
                        str = "up";
                    }
                } else {
                    str = "rm";
                }
            } else {
                str = "add";
            }
            sb2.append(str);
            sb2.append(",s:");
            sb2.append(this.f5656b);
            sb2.append("c:");
            sb2.append(this.f5658d);
            sb2.append(",p:");
            sb2.append(this.f5657c);
            sb2.append("]");
            return sb2.toString();
        }
    }

    public a(z zVar) {
        this.f5652d = zVar;
    }

    public final boolean a(int i10) {
        ArrayList<b> arrayList = this.f5651c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = arrayList.get(i11);
            int i12 = bVar.f5655a;
            if (i12 == 8) {
                if (f(bVar.f5658d, i11 + 1) == i10) {
                    return true;
                }
            } else if (i12 == 1) {
                int i13 = bVar.f5656b;
                int i14 = bVar.f5658d + i13;
                while (i13 < i14) {
                    if (f(i13, i11 + 1) == i10) {
                        return true;
                    }
                    i13++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public final void b() {
        ArrayList<b> arrayList = this.f5651c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((z) this.f5652d).a(arrayList.get(i10));
        }
        l(arrayList);
        this.f5654f = 0;
    }

    public final void c() {
        b();
        ArrayList<b> arrayList = this.f5650b;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = arrayList.get(i10);
            int i11 = bVar.f5655a;
            InterfaceC0056a interfaceC0056a = this.f5652d;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 4) {
                        if (i11 == 8) {
                            z zVar = (z) interfaceC0056a;
                            zVar.a(bVar);
                            zVar.e(bVar.f5656b, bVar.f5658d);
                        }
                    } else {
                        z zVar2 = (z) interfaceC0056a;
                        zVar2.a(bVar);
                        zVar2.c(bVar.f5657c, bVar.f5656b, bVar.f5658d);
                    }
                } else {
                    z zVar3 = (z) interfaceC0056a;
                    zVar3.a(bVar);
                    int i12 = bVar.f5656b;
                    int i13 = bVar.f5658d;
                    RecyclerView recyclerView = zVar3.f5836a;
                    recyclerView.S(i12, i13, true);
                    recyclerView.f5493s0 = true;
                    recyclerView.f5487p0.f5510c += i13;
                }
            } else {
                z zVar4 = (z) interfaceC0056a;
                zVar4.a(bVar);
                zVar4.d(bVar.f5656b, bVar.f5658d);
            }
        }
        l(arrayList);
        this.f5654f = 0;
    }

    public final void d(b bVar) {
        int i10;
        u0.e eVar;
        boolean z10;
        int i11 = bVar.f5655a;
        if (i11 != 1 && i11 != 8) {
            int m4 = m(bVar.f5656b, i11);
            int i12 = bVar.f5656b;
            int i13 = bVar.f5655a;
            if (i13 != 2) {
                if (i13 == 4) {
                    i10 = 1;
                } else {
                    throw new IllegalArgumentException("op should be remove or update." + bVar);
                }
            } else {
                i10 = 0;
            }
            int i14 = 1;
            int i15 = 1;
            while (true) {
                int i16 = bVar.f5658d;
                eVar = this.f5649a;
                if (i14 >= i16) {
                    break;
                }
                int m7 = m((i10 * i14) + bVar.f5656b, bVar.f5655a);
                int i17 = bVar.f5655a;
                if (i17 == 2 ? m7 == m4 : !(i17 != 4 || m7 != m4 + 1)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    i15++;
                } else {
                    b h = h(bVar.f5657c, i17, m4, i15);
                    e(h, i12);
                    h.f5657c = null;
                    eVar.a(h);
                    if (bVar.f5655a == 4) {
                        i12 += i15;
                    }
                    i15 = 1;
                    m4 = m7;
                }
                i14++;
            }
            Object obj = bVar.f5657c;
            bVar.f5657c = null;
            eVar.a(bVar);
            if (i15 > 0) {
                b h10 = h(obj, bVar.f5655a, m4, i15);
                e(h10, i12);
                h10.f5657c = null;
                eVar.a(h10);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("should not dispatch add or move for pre layout");
    }

    public final void e(b bVar, int i10) {
        z zVar = (z) this.f5652d;
        zVar.a(bVar);
        int i11 = bVar.f5655a;
        if (i11 != 2) {
            if (i11 == 4) {
                zVar.c(bVar.f5657c, i10, bVar.f5658d);
                return;
            }
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
        int i12 = bVar.f5658d;
        RecyclerView recyclerView = zVar.f5836a;
        recyclerView.S(i10, i12, true);
        recyclerView.f5493s0 = true;
        recyclerView.f5487p0.f5510c += i12;
    }

    public final int f(int i10, int i11) {
        ArrayList<b> arrayList = this.f5651c;
        int size = arrayList.size();
        while (i11 < size) {
            b bVar = arrayList.get(i11);
            int i12 = bVar.f5655a;
            if (i12 == 8) {
                int i13 = bVar.f5656b;
                if (i13 == i10) {
                    i10 = bVar.f5658d;
                } else {
                    if (i13 < i10) {
                        i10--;
                    }
                    if (bVar.f5658d <= i10) {
                        i10++;
                    }
                }
            } else {
                int i14 = bVar.f5656b;
                if (i14 > i10) {
                    continue;
                } else if (i12 == 2) {
                    int i15 = bVar.f5658d;
                    if (i10 < i14 + i15) {
                        return -1;
                    }
                    i10 -= i15;
                } else if (i12 == 1) {
                    i10 += bVar.f5658d;
                }
            }
            i11++;
        }
        return i10;
    }

    public final boolean g() {
        if (this.f5650b.size() > 0) {
            return true;
        }
        return false;
    }

    public final b h(Object obj, int i10, int i11, int i12) {
        b bVar = (b) this.f5649a.b();
        if (bVar == null) {
            return new b(obj, i10, i11, i12);
        }
        bVar.f5655a = i10;
        bVar.f5656b = i11;
        bVar.f5658d = i12;
        bVar.f5657c = obj;
        return bVar;
    }

    public final void i(b bVar) {
        this.f5651c.add(bVar);
        int i10 = bVar.f5655a;
        InterfaceC0056a interfaceC0056a = this.f5652d;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 4) {
                    if (i10 == 8) {
                        ((z) interfaceC0056a).e(bVar.f5656b, bVar.f5658d);
                        return;
                    } else {
                        throw new IllegalArgumentException("Unknown update op type for " + bVar);
                    }
                }
                ((z) interfaceC0056a).c(bVar.f5657c, bVar.f5656b, bVar.f5658d);
                return;
            }
            int i11 = bVar.f5656b;
            int i12 = bVar.f5658d;
            RecyclerView recyclerView = ((z) interfaceC0056a).f5836a;
            recyclerView.S(i11, i12, false);
            recyclerView.f5493s0 = true;
            return;
        }
        ((z) interfaceC0056a).d(bVar.f5656b, bVar.f5658d);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j() {
        int i10;
        char c10;
        int i11;
        int i12;
        boolean z10;
        char c11;
        b h;
        int i13;
        int i14;
        b h10;
        boolean z11;
        boolean z12;
        int i15;
        int i16;
        int i17;
        b h11;
        int i18;
        ArrayList<b> arrayList = this.f5650b;
        t tVar = this.f5653e;
        tVar.getClass();
        while (true) {
            int size = arrayList.size() - 1;
            boolean z13 = false;
            while (true) {
                i10 = 8;
                c10 = 65535;
                if (size >= 0) {
                    if (arrayList.get(size).f5655a == 8) {
                        if (z13) {
                            break;
                        }
                    } else {
                        z13 = true;
                    }
                    size--;
                } else {
                    size = -1;
                    break;
                }
            }
            i11 = 2;
            if (size == -1) {
                break;
            }
            int i19 = size + 1;
            b bVar = arrayList.get(size);
            b bVar2 = arrayList.get(i19);
            int i20 = bVar2.f5655a;
            if (i20 != 1) {
                t.a aVar = tVar.f5828a;
                if (i20 != 2) {
                    if (i20 == 4) {
                        int i21 = bVar.f5658d;
                        int i22 = bVar2.f5656b;
                        if (i21 < i22) {
                            bVar2.f5656b = i22 - 1;
                        } else {
                            int i23 = bVar2.f5658d;
                            if (i21 < i22 + i23) {
                                bVar2.f5658d = i23 - 1;
                                h = ((a) aVar).h(bVar2.f5657c, 4, bVar.f5656b, 1);
                                i13 = bVar.f5656b;
                                i14 = bVar2.f5656b;
                                if (i13 > i14) {
                                    bVar2.f5656b = i14 + 1;
                                } else {
                                    int i24 = i14 + bVar2.f5658d;
                                    if (i13 < i24) {
                                        int i25 = i24 - i13;
                                        h10 = ((a) aVar).h(bVar2.f5657c, 4, i13 + 1, i25);
                                        bVar2.f5658d -= i25;
                                        arrayList.set(i19, bVar);
                                        if (bVar2.f5658d > 0) {
                                            arrayList.set(size, bVar2);
                                        } else {
                                            arrayList.remove(size);
                                            a aVar2 = (a) aVar;
                                            aVar2.getClass();
                                            bVar2.f5657c = null;
                                            aVar2.f5649a.a(bVar2);
                                        }
                                        if (h != null) {
                                            arrayList.add(size, h);
                                        }
                                        if (h10 != null) {
                                            arrayList.add(size, h10);
                                        }
                                    }
                                }
                                h10 = null;
                                arrayList.set(i19, bVar);
                                if (bVar2.f5658d > 0) {
                                }
                                if (h != null) {
                                }
                                if (h10 != null) {
                                }
                            }
                        }
                        h = null;
                        i13 = bVar.f5656b;
                        i14 = bVar2.f5656b;
                        if (i13 > i14) {
                        }
                        h10 = null;
                        arrayList.set(i19, bVar);
                        if (bVar2.f5658d > 0) {
                        }
                        if (h != null) {
                        }
                        if (h10 != null) {
                        }
                    }
                } else {
                    int i26 = bVar.f5656b;
                    int i27 = bVar.f5658d;
                    if (i26 < i27) {
                        if (bVar2.f5656b == i26 && bVar2.f5658d == i27 - i26) {
                            z12 = true;
                            z11 = false;
                            i15 = bVar2.f5656b;
                            if (i27 >= i15) {
                            }
                            i16 = bVar.f5656b;
                            i17 = bVar2.f5656b;
                            if (i16 > i17) {
                            }
                            h11 = null;
                            if (z12) {
                            }
                        } else {
                            z12 = false;
                            z11 = z12;
                            i15 = bVar2.f5656b;
                            if (i27 >= i15) {
                                bVar2.f5656b = i15 - 1;
                            } else {
                                int i28 = bVar2.f5658d;
                                if (i27 < i15 + i28) {
                                    bVar2.f5658d = i28 - 1;
                                    bVar.f5655a = 2;
                                    bVar.f5658d = 1;
                                    if (bVar2.f5658d == 0) {
                                        arrayList.remove(i19);
                                        a aVar3 = (a) aVar;
                                        aVar3.getClass();
                                        bVar2.f5657c = null;
                                        aVar3.f5649a.a(bVar2);
                                    }
                                }
                            }
                            i16 = bVar.f5656b;
                            i17 = bVar2.f5656b;
                            if (i16 > i17) {
                                bVar2.f5656b = i17 + 1;
                            } else {
                                int i29 = i17 + bVar2.f5658d;
                                if (i16 < i29) {
                                    h11 = ((a) aVar).h(null, 2, i16 + 1, i29 - i16);
                                    bVar2.f5658d = bVar.f5656b - bVar2.f5656b;
                                    if (z12) {
                                        arrayList.set(size, bVar2);
                                        arrayList.remove(i19);
                                        a aVar4 = (a) aVar;
                                        aVar4.getClass();
                                        bVar.f5657c = null;
                                        aVar4.f5649a.a(bVar);
                                    } else {
                                        if (z11) {
                                            if (h11 != null) {
                                                int i30 = bVar.f5656b;
                                                if (i30 > h11.f5656b) {
                                                    bVar.f5656b = i30 - h11.f5658d;
                                                }
                                                int i31 = bVar.f5658d;
                                                if (i31 > h11.f5656b) {
                                                    bVar.f5658d = i31 - h11.f5658d;
                                                }
                                            }
                                            int i32 = bVar.f5656b;
                                            if (i32 > bVar2.f5656b) {
                                                bVar.f5656b = i32 - bVar2.f5658d;
                                            }
                                            int i33 = bVar.f5658d;
                                            if (i33 > bVar2.f5656b) {
                                                bVar.f5658d = i33 - bVar2.f5658d;
                                            }
                                        } else {
                                            if (h11 != null) {
                                                int i34 = bVar.f5656b;
                                                if (i34 >= h11.f5656b) {
                                                    bVar.f5656b = i34 - h11.f5658d;
                                                }
                                                int i35 = bVar.f5658d;
                                                if (i35 >= h11.f5656b) {
                                                    bVar.f5658d = i35 - h11.f5658d;
                                                }
                                            }
                                            int i36 = bVar.f5656b;
                                            if (i36 >= bVar2.f5656b) {
                                                bVar.f5656b = i36 - bVar2.f5658d;
                                            }
                                            int i37 = bVar.f5658d;
                                            if (i37 >= bVar2.f5656b) {
                                                bVar.f5658d = i37 - bVar2.f5658d;
                                            }
                                        }
                                        arrayList.set(size, bVar2);
                                        if (bVar.f5656b != bVar.f5658d) {
                                            arrayList.set(i19, bVar);
                                        } else {
                                            arrayList.remove(i19);
                                        }
                                        if (h11 != null) {
                                            arrayList.add(size, h11);
                                        }
                                    }
                                }
                            }
                            h11 = null;
                            if (z12) {
                            }
                        }
                    } else if (bVar2.f5656b == i27 + 1 && bVar2.f5658d == i26 - i27) {
                        z12 = true;
                        z11 = z12;
                        i15 = bVar2.f5656b;
                        if (i27 >= i15) {
                        }
                        i16 = bVar.f5656b;
                        i17 = bVar2.f5656b;
                        if (i16 > i17) {
                        }
                        h11 = null;
                        if (z12) {
                        }
                    } else {
                        z11 = true;
                        z12 = false;
                        i15 = bVar2.f5656b;
                        if (i27 >= i15) {
                        }
                        i16 = bVar.f5656b;
                        i17 = bVar2.f5656b;
                        if (i16 > i17) {
                        }
                        h11 = null;
                        if (z12) {
                        }
                    }
                }
            } else {
                int i38 = bVar.f5658d;
                int i39 = bVar2.f5656b;
                if (i38 < i39) {
                    i18 = -1;
                } else {
                    i18 = 0;
                }
                int i40 = bVar.f5656b;
                if (i40 < i39) {
                    i18++;
                }
                if (i39 <= i40) {
                    bVar.f5656b = i40 + bVar2.f5658d;
                }
                int i41 = bVar2.f5656b;
                if (i41 <= i38) {
                    bVar.f5658d = i38 + bVar2.f5658d;
                }
                bVar2.f5656b = i41 + i18;
                arrayList.set(size, bVar2);
                arrayList.set(i19, bVar);
            }
        }
        int size2 = arrayList.size();
        int i42 = 0;
        while (i42 < size2) {
            b bVar3 = arrayList.get(i42);
            int i43 = bVar3.f5655a;
            if (i43 != 1) {
                u0.e eVar = this.f5649a;
                InterfaceC0056a interfaceC0056a = this.f5652d;
                if (i43 != i11) {
                    if (i43 != 4) {
                        if (i43 == i10) {
                            i(bVar3);
                        }
                        i12 = i11;
                    } else {
                        int i44 = bVar3.f5656b;
                        int i45 = bVar3.f5658d + i44;
                        int i46 = i44;
                        int i47 = 0;
                        while (i44 < i45) {
                            if (((z) interfaceC0056a).b(i44) == null && !a(i44)) {
                                if (c10 == 1) {
                                    i(h(bVar3.f5657c, 4, i46, i47));
                                    i46 = i44;
                                    i47 = 0;
                                }
                                c10 = 0;
                            } else {
                                if (c10 == 0) {
                                    d(h(bVar3.f5657c, 4, i46, i47));
                                    i46 = i44;
                                    i47 = 0;
                                }
                                c10 = 1;
                            }
                            i47++;
                            i44++;
                        }
                        if (i47 != bVar3.f5658d) {
                            Object obj = bVar3.f5657c;
                            bVar3.f5657c = null;
                            eVar.a(bVar3);
                            bVar3 = h(obj, 4, i46, i47);
                        }
                        if (c10 == 0) {
                            d(bVar3);
                        } else {
                            i(bVar3);
                        }
                        i12 = 2;
                    }
                } else {
                    int i48 = bVar3.f5656b;
                    int i49 = bVar3.f5658d + i48;
                    int i50 = i48;
                    int i51 = 0;
                    char c12 = 65535;
                    while (i50 < i49) {
                        if (((z) interfaceC0056a).b(i50) == null && !a(i50)) {
                            if (c12 == 1) {
                                i(h(null, 2, i48, i51));
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            c11 = 0;
                        } else {
                            if (c12 == 0) {
                                d(h(null, 2, i48, i51));
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            c11 = 1;
                        }
                        if (z10) {
                            i50 -= i51;
                            i49 -= i51;
                            i51 = 1;
                        } else {
                            i51++;
                        }
                        i50++;
                        c12 = c11;
                    }
                    if (i51 != bVar3.f5658d) {
                        bVar3.f5657c = null;
                        eVar.a(bVar3);
                        i12 = 2;
                        bVar3 = h(null, 2, i48, i51);
                    } else {
                        i12 = 2;
                    }
                    if (c12 == 0) {
                        d(bVar3);
                    } else {
                        i(bVar3);
                    }
                }
            } else {
                i12 = i11;
                i(bVar3);
            }
            i42++;
            i11 = i12;
            i10 = 8;
            c10 = 65535;
        }
        arrayList.clear();
    }

    public final void k(b bVar) {
        bVar.f5657c = null;
        this.f5649a.a(bVar);
    }

    public final void l(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            k((b) arrayList.get(i10));
        }
        arrayList.clear();
    }

    public final int m(int i10, int i11) {
        int i12;
        int i13;
        ArrayList<b> arrayList = this.f5651c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            b bVar = arrayList.get(size);
            int i14 = bVar.f5655a;
            if (i14 == 8) {
                int i15 = bVar.f5656b;
                int i16 = bVar.f5658d;
                if (i15 < i16) {
                    i13 = i15;
                    i12 = i16;
                } else {
                    i12 = i15;
                    i13 = i16;
                }
                if (i10 >= i13 && i10 <= i12) {
                    if (i13 == i15) {
                        if (i11 == 1) {
                            bVar.f5658d = i16 + 1;
                        } else if (i11 == 2) {
                            bVar.f5658d = i16 - 1;
                        }
                        i10++;
                    } else {
                        if (i11 == 1) {
                            bVar.f5656b = i15 + 1;
                        } else if (i11 == 2) {
                            bVar.f5656b = i15 - 1;
                        }
                        i10--;
                    }
                } else if (i10 < i15) {
                    if (i11 == 1) {
                        bVar.f5656b = i15 + 1;
                        bVar.f5658d = i16 + 1;
                    } else if (i11 == 2) {
                        bVar.f5656b = i15 - 1;
                        bVar.f5658d = i16 - 1;
                    }
                }
            } else {
                int i17 = bVar.f5656b;
                if (i17 <= i10) {
                    if (i14 == 1) {
                        i10 -= bVar.f5658d;
                    } else if (i14 == 2) {
                        i10 += bVar.f5658d;
                    }
                } else if (i11 == 1) {
                    bVar.f5656b = i17 + 1;
                } else if (i11 == 2) {
                    bVar.f5656b = i17 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            b bVar2 = arrayList.get(size2);
            if (bVar2.f5655a == 8) {
                int i18 = bVar2.f5658d;
                if (i18 == bVar2.f5656b || i18 < 0) {
                    arrayList.remove(size2);
                    k(bVar2);
                }
            } else if (bVar2.f5658d <= 0) {
                arrayList.remove(size2);
                k(bVar2);
            }
        }
        return i10;
    }
}
