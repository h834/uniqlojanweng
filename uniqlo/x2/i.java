package x2;

import java.util.ArrayList;
import java.util.Collections;

/* compiled from: SlidingPercentile.java */
/* loaded from: classes.dex */
public final class i {
    public static final s0.d h = new s0.d(4);

    /* renamed from: i, reason: collision with root package name */
    public static final k2.a f35106i = new k2.a(3);

    /* renamed from: a, reason: collision with root package name */
    public final int f35107a;

    /* renamed from: e, reason: collision with root package name */
    public int f35111e;

    /* renamed from: f, reason: collision with root package name */
    public int f35112f;

    /* renamed from: g, reason: collision with root package name */
    public int f35113g;

    /* renamed from: c, reason: collision with root package name */
    public final a[] f35109c = new a[5];

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList<a> f35108b = new ArrayList<>();

    /* renamed from: d, reason: collision with root package name */
    public int f35110d = -1;

    /* compiled from: SlidingPercentile.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public int f35114a;

        /* renamed from: b, reason: collision with root package name */
        public int f35115b;

        /* renamed from: c, reason: collision with root package name */
        public float f35116c;
    }

    public i(int i10) {
        this.f35107a = i10;
    }

    public final void a(int i10, float f10) {
        a aVar;
        int i11 = this.f35110d;
        ArrayList<a> arrayList = this.f35108b;
        if (i11 != 1) {
            Collections.sort(arrayList, h);
            this.f35110d = 1;
        }
        int i12 = this.f35113g;
        a[] aVarArr = this.f35109c;
        if (i12 > 0) {
            int i13 = i12 - 1;
            this.f35113g = i13;
            aVar = aVarArr[i13];
        } else {
            aVar = new a();
        }
        int i14 = this.f35111e;
        this.f35111e = i14 + 1;
        aVar.f35114a = i14;
        aVar.f35115b = i10;
        aVar.f35116c = f10;
        arrayList.add(aVar);
        this.f35112f += i10;
        while (true) {
            int i15 = this.f35112f;
            int i16 = this.f35107a;
            if (i15 > i16) {
                int i17 = i15 - i16;
                a aVar2 = arrayList.get(0);
                int i18 = aVar2.f35115b;
                if (i18 <= i17) {
                    this.f35112f -= i18;
                    arrayList.remove(0);
                    int i19 = this.f35113g;
                    if (i19 < 5) {
                        this.f35113g = i19 + 1;
                        aVarArr[i19] = aVar2;
                    }
                } else {
                    aVar2.f35115b = i18 - i17;
                    this.f35112f -= i17;
                }
            } else {
                return;
            }
        }
    }

    public final float b() {
        int i10 = this.f35110d;
        ArrayList<a> arrayList = this.f35108b;
        if (i10 != 0) {
            Collections.sort(arrayList, f35106i);
            this.f35110d = 0;
        }
        float f10 = 0.5f * this.f35112f;
        int i11 = 0;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            a aVar = arrayList.get(i12);
            i11 += aVar.f35115b;
            if (i11 >= f10) {
                return aVar.f35116c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return arrayList.get(arrayList.size() - 1).f35116c;
    }
}
