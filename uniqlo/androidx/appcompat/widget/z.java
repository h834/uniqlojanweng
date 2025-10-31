package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.RectF;
import android.os.Build;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: AppCompatTextViewAutoSizeHelper.java */
/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public int f2757a = 0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2758b = false;

    /* renamed from: c, reason: collision with root package name */
    public float f2759c = -1.0f;

    /* renamed from: d, reason: collision with root package name */
    public float f2760d = -1.0f;

    /* renamed from: e, reason: collision with root package name */
    public float f2761e = -1.0f;

    /* renamed from: f, reason: collision with root package name */
    public int[] f2762f = new int[0];

    /* renamed from: g, reason: collision with root package name */
    public boolean f2763g = false;

    @NonNull
    public final TextView h;

    /* renamed from: i, reason: collision with root package name */
    public final Context f2764i;

    /* compiled from: AppCompatTextViewAutoSizeHelper.java */
    /* loaded from: classes.dex */
    public static class a extends c {
    }

    /* compiled from: AppCompatTextViewAutoSizeHelper.java */
    /* loaded from: classes.dex */
    public static class b extends a {
    }

    /* compiled from: AppCompatTextViewAutoSizeHelper.java */
    /* loaded from: classes.dex */
    public static class c {
    }

    static {
        new RectF();
        new ConcurrentHashMap();
        new ConcurrentHashMap();
    }

    public z(@NonNull TextView textView) {
        this.h = textView;
        this.f2764i = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            new b();
        } else {
            new a();
        }
    }

    public static int[] a(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i10 : iArr) {
            if (i10 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i10)) < 0) {
                arrayList.add(Integer.valueOf(i10));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i11 = 0; i11 < size; i11++) {
            iArr2[i11] = ((Integer) arrayList.get(i11)).intValue();
        }
        return iArr2;
    }

    public final boolean b() {
        if (d() && this.f2757a == 1) {
            if (!this.f2763g || this.f2762f.length == 0) {
                int floor = ((int) Math.floor((this.f2761e - this.f2760d) / this.f2759c)) + 1;
                int[] iArr = new int[floor];
                for (int i10 = 0; i10 < floor; i10++) {
                    iArr[i10] = Math.round((i10 * this.f2759c) + this.f2760d);
                }
                this.f2762f = a(iArr);
            }
            this.f2758b = true;
        } else {
            this.f2758b = false;
        }
        return this.f2758b;
    }

    public final boolean c() {
        boolean z10;
        if (this.f2762f.length > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f2763g = z10;
        if (z10) {
            this.f2757a = 1;
            this.f2760d = r0[0];
            this.f2761e = r0[r1 - 1];
            this.f2759c = -1.0f;
        }
        return z10;
    }

    public final boolean d() {
        return !(this.h instanceof j);
    }

    public final void e(float f10, float f11, float f12) {
        if (f10 > 0.0f) {
            if (f11 > f10) {
                if (f12 > 0.0f) {
                    this.f2757a = 1;
                    this.f2760d = f10;
                    this.f2761e = f11;
                    this.f2759c = f12;
                    this.f2763g = false;
                    return;
                }
                throw new IllegalArgumentException("The auto-size step granularity (" + f12 + "px) is less or equal to (0px)");
            }
            throw new IllegalArgumentException("Maximum auto-size text size (" + f11 + "px) is less or equal to minimum auto-size text size (" + f10 + "px)");
        }
        throw new IllegalArgumentException("Minimum auto-size text size (" + f10 + "px) is less or equal to (0px)");
    }
}
