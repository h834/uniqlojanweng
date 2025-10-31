package p6;

import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* compiled from: MemorySizeCalculator.java */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f27128a;

    /* renamed from: b, reason: collision with root package name */
    public final int f27129b;

    /* renamed from: c, reason: collision with root package name */
    public final int f27130c;

    /* compiled from: MemorySizeCalculator.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final Context f27131a;

        /* renamed from: b, reason: collision with root package name */
        public final ActivityManager f27132b;

        /* renamed from: c, reason: collision with root package name */
        public final b f27133c;

        /* renamed from: d, reason: collision with root package name */
        public final float f27134d;

        public a(Context context) {
            this.f27134d = 1;
            this.f27131a = context;
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            this.f27132b = activityManager;
            this.f27133c = new b(context.getResources().getDisplayMetrics());
            if (activityManager.isLowRamDevice()) {
                this.f27134d = 0.0f;
            }
        }
    }

    /* compiled from: MemorySizeCalculator.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final DisplayMetrics f27135a;

        public b(DisplayMetrics displayMetrics) {
            this.f27135a = displayMetrics;
        }
    }

    public i(a aVar) {
        int i10;
        float f10;
        boolean z10;
        Context context = aVar.f27131a;
        ActivityManager activityManager = aVar.f27132b;
        if (activityManager.isLowRamDevice()) {
            i10 = 2097152;
        } else {
            i10 = 4194304;
        }
        this.f27130c = i10;
        float memoryClass = activityManager.getMemoryClass() * 1024 * 1024;
        if (activityManager.isLowRamDevice()) {
            f10 = 0.33f;
        } else {
            f10 = 0.4f;
        }
        int round = Math.round(memoryClass * f10);
        DisplayMetrics displayMetrics = aVar.f27133c.f27135a;
        float f11 = displayMetrics.widthPixels * displayMetrics.heightPixels * 4;
        float f12 = aVar.f27134d;
        int round2 = Math.round(f11 * f12);
        int round3 = Math.round(f11 * 2.0f);
        int i11 = round - i10;
        int i12 = round3 + round2;
        if (i12 <= i11) {
            this.f27129b = round3;
            this.f27128a = round2;
        } else {
            float f13 = i11 / (f12 + 2.0f);
            this.f27129b = Math.round(2.0f * f13);
            this.f27128a = Math.round(f13 * f12);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb2 = new StringBuilder("Calculation complete, Calculated memory cache size: ");
            sb2.append(Formatter.formatFileSize(context, this.f27129b));
            sb2.append(", pool size: ");
            sb2.append(Formatter.formatFileSize(context, this.f27128a));
            sb2.append(", byte array size: ");
            sb2.append(Formatter.formatFileSize(context, i10));
            sb2.append(", memory class limited? ");
            if (i12 > round) {
                z10 = true;
            } else {
                z10 = false;
            }
            sb2.append(z10);
            sb2.append(", max size: ");
            sb2.append(Formatter.formatFileSize(context, round));
            sb2.append(", memoryClass: ");
            sb2.append(activityManager.getMemoryClass());
            sb2.append(", isLowMemoryDevice: ");
            sb2.append(activityManager.isLowRamDevice());
            Log.d("MemorySizeCalculator", sb2.toString());
        }
    }
}
