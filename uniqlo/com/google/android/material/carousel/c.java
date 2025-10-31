package com.google.android.material.carousel;

import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import com.google.android.material.carousel.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: KeylineStateList.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final b f9153a;

    /* renamed from: b, reason: collision with root package name */
    public final List<b> f9154b;

    /* renamed from: c, reason: collision with root package name */
    public final List<b> f9155c;

    /* renamed from: d, reason: collision with root package name */
    public final float[] f9156d;

    /* renamed from: e, reason: collision with root package name */
    public final float[] f9157e;

    /* renamed from: f, reason: collision with root package name */
    public final float f9158f;

    /* renamed from: g, reason: collision with root package name */
    public final float f9159g;

    public c(@NonNull b bVar, ArrayList arrayList, ArrayList arrayList2) {
        this.f9153a = bVar;
        this.f9154b = Collections.unmodifiableList(arrayList);
        this.f9155c = Collections.unmodifiableList(arrayList2);
        float f10 = ((b) arrayList.get(arrayList.size() - 1)).b().f9147a - bVar.b().f9147a;
        this.f9158f = f10;
        float f11 = bVar.d().f9147a - ((b) arrayList2.get(arrayList2.size() - 1)).d().f9147a;
        this.f9159g = f11;
        this.f9156d = b(f10, arrayList, true);
        this.f9157e = b(f11, arrayList2, false);
    }

    public static float[] b(float f10, ArrayList arrayList, boolean z10) {
        float f11;
        float f12;
        int size = arrayList.size();
        float[] fArr = new float[size];
        for (int i10 = 1; i10 < size; i10++) {
            int i11 = i10 - 1;
            b bVar = (b) arrayList.get(i11);
            b bVar2 = (b) arrayList.get(i10);
            if (z10) {
                f11 = bVar2.b().f9147a - bVar.b().f9147a;
            } else {
                f11 = bVar.d().f9147a - bVar2.d().f9147a;
            }
            float f13 = f11 / f10;
            if (i10 == size - 1) {
                f12 = 1.0f;
            } else {
                f12 = fArr[i11] + f13;
            }
            fArr[i10] = f12;
        }
        return fArr;
    }

    public static b c(b bVar, int i10, int i11, float f10, int i12, int i13, float f11) {
        boolean z10;
        ArrayList arrayList = new ArrayList(bVar.f9136b);
        arrayList.add(i11, (b.C0117b) arrayList.remove(i10));
        b.a aVar = new b.a(bVar.f9135a, f11);
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            b.C0117b c0117b = (b.C0117b) arrayList.get(i14);
            float f12 = c0117b.f9150d;
            float f13 = (f12 / 2.0f) + f10;
            if (i14 >= i12 && i14 <= i13) {
                z10 = true;
            } else {
                z10 = false;
            }
            aVar.b(f13, c0117b.f9149c, f12, z10, c0117b.f9151e, c0117b.f9152f);
            f10 += c0117b.f9150d;
        }
        return aVar.d();
    }

    public final b a(float f10, float f11, float f12) {
        float a10;
        List<b> list;
        float[] fArr;
        float[] fArr2;
        float f13 = this.f9158f + f11;
        float f14 = f12 - this.f9159g;
        if (f10 < f13) {
            a10 = ec.a.a(1.0f, 0.0f, f11, f13, f10);
            list = this.f9154b;
            fArr = this.f9156d;
        } else if (f10 > f14) {
            a10 = ec.a.a(0.0f, 1.0f, f14, f12, f10);
            list = this.f9155c;
            fArr = this.f9157e;
        } else {
            return this.f9153a;
        }
        int size = list.size();
        float f15 = fArr[0];
        int i10 = 1;
        while (true) {
            if (i10 < size) {
                float f16 = fArr[i10];
                if (a10 <= f16) {
                    fArr2 = new float[]{ec.a.a(0.0f, 1.0f, f15, f16, a10), i10 - 1, i10};
                    break;
                }
                i10++;
                f15 = f16;
            } else {
                fArr2 = new float[]{0.0f, 0.0f, 0.0f};
                break;
            }
        }
        b bVar = list.get((int) fArr2[1]);
        b bVar2 = list.get((int) fArr2[2]);
        float f17 = fArr2[0];
        if (bVar.f9135a == bVar2.f9135a) {
            List<b.C0117b> list2 = bVar.f9136b;
            int size2 = list2.size();
            List<b.C0117b> list3 = bVar2.f9136b;
            if (size2 == list3.size()) {
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    b.C0117b c0117b = list2.get(i11);
                    b.C0117b c0117b2 = list3.get(i11);
                    float f18 = c0117b.f9147a;
                    float f19 = c0117b2.f9147a;
                    LinearInterpolator linearInterpolator = ec.a.f12767a;
                    float a11 = androidx.activity.b.a(f19, f18, f17, f18);
                    float f20 = c0117b2.f9148b;
                    float f21 = c0117b.f9148b;
                    float a12 = androidx.activity.b.a(f20, f21, f17, f21);
                    float f22 = c0117b2.f9149c;
                    float f23 = c0117b.f9149c;
                    float a13 = androidx.activity.b.a(f22, f23, f17, f23);
                    float f24 = c0117b2.f9150d;
                    float f25 = c0117b.f9150d;
                    arrayList.add(new b.C0117b(a11, a12, a13, androidx.activity.b.a(f24, f25, f17, f25), false, 0.0f));
                }
                return new b(bVar.f9135a, arrayList, ec.a.b(f17, bVar.f9137c, bVar2.f9137c), ec.a.b(f17, bVar.f9138d, bVar2.f9138d));
            }
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
    }
}
