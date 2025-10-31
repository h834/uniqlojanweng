package u6;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.locks.Lock;
import u6.j;

/* compiled from: Downsampler.java */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: f, reason: collision with root package name */
    public static final k6.f<k6.b> f32184f = k6.f.a(k6.b.DEFAULT, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat");

    /* renamed from: g, reason: collision with root package name */
    public static final k6.f<k6.h> f32185g = k6.f.a(k6.h.SRGB, "com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");
    public static final k6.f<Boolean> h;

    /* renamed from: i, reason: collision with root package name */
    public static final k6.f<Boolean> f32186i;

    /* renamed from: j, reason: collision with root package name */
    public static final a f32187j;

    /* renamed from: k, reason: collision with root package name */
    public static final ArrayDeque f32188k;

    /* renamed from: a, reason: collision with root package name */
    public final o6.d f32189a;

    /* renamed from: b, reason: collision with root package name */
    public final DisplayMetrics f32190b;

    /* renamed from: c, reason: collision with root package name */
    public final o6.b f32191c;

    /* renamed from: d, reason: collision with root package name */
    public final List<ImageHeaderParser> f32192d;

    /* renamed from: e, reason: collision with root package name */
    public final p f32193e;

    /* compiled from: Downsampler.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(Bitmap bitmap, o6.d dVar);

        void b();
    }

    static {
        j.e eVar = j.f32177a;
        Boolean bool = Boolean.FALSE;
        h = k6.f.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize");
        f32186i = k6.f.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");
        Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f32187j = new a();
        Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        char[] cArr = h7.k.f15616a;
        f32188k = new ArrayDeque(0);
    }

    public k(ArrayList arrayList, DisplayMetrics displayMetrics, o6.d dVar, o6.b bVar) {
        if (p.f32199f == null) {
            synchronized (p.class) {
                if (p.f32199f == null) {
                    p.f32199f = new p();
                }
            }
        }
        this.f32193e = p.f32199f;
        this.f32192d = arrayList;
        h7.j.b(displayMetrics);
        this.f32190b = displayMetrics;
        h7.j.b(dVar);
        this.f32189a = dVar;
        h7.j.b(bVar);
        this.f32191c = bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:?, code lost:
    
        throw r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap c(q qVar, BitmapFactory.Options options, b bVar, o6.d dVar) {
        if (!options.inJustDecodeBounds) {
            bVar.b();
            qVar.c();
        }
        int i10 = options.outWidth;
        int i11 = options.outHeight;
        String str = options.outMimeType;
        Lock lock = w.f32228d;
        lock.lock();
        try {
            try {
                Bitmap b9 = qVar.b(options);
                lock.unlock();
                return b9;
            } catch (IllegalArgumentException e10) {
                IOException e11 = e(e10, i10, i11, str, options);
                if (Log.isLoggable("Downsampler", 3)) {
                    Log.d("Downsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", e11);
                }
                Bitmap bitmap = options.inBitmap;
                if (bitmap != null) {
                    try {
                        dVar.d(bitmap);
                        options.inBitmap = null;
                        Bitmap c10 = c(qVar, options, bVar, dVar);
                        w.f32228d.unlock();
                        return c10;
                    } catch (IOException unused) {
                        throw e11;
                    }
                }
                throw e11;
            }
        } catch (Throwable th2) {
            w.f32228d.unlock();
            throw th2;
        }
    }

    public static String d(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public static IOException e(IllegalArgumentException illegalArgumentException, int i10, int i11, String str, BitmapFactory.Options options) {
        StringBuilder j10 = androidx.activity.b.j("Exception decoding bitmap, outWidth: ", i10, ", outHeight: ", i11, ", outMimeType: ");
        j10.append(str);
        j10.append(", inBitmap: ");
        j10.append(d(options.inBitmap));
        return new IOException(j10.toString(), illegalArgumentException);
    }

    public static void f(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.inPreferredColorSpace = null;
        options.outColorSpace = null;
        options.outConfig = null;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public final d a(q qVar, int i10, int i11, k6.g gVar, b bVar) {
        ArrayDeque arrayDeque;
        BitmapFactory.Options options;
        BitmapFactory.Options options2;
        boolean z10;
        byte[] bArr = (byte[]) this.f32191c.c(65536, byte[].class);
        synchronized (k.class) {
            arrayDeque = f32188k;
            synchronized (arrayDeque) {
                options = (BitmapFactory.Options) arrayDeque.poll();
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                f(options);
            }
            options2 = options;
        }
        options2.inTempStorage = bArr;
        k6.b bVar2 = (k6.b) gVar.c(f32184f);
        k6.h hVar = (k6.h) gVar.c(f32185g);
        j jVar = (j) gVar.c(j.f32182f);
        boolean booleanValue = ((Boolean) gVar.c(h)).booleanValue();
        k6.f<Boolean> fVar = f32186i;
        if (gVar.c(fVar) != null && ((Boolean) gVar.c(fVar)).booleanValue()) {
            z10 = true;
        } else {
            z10 = false;
        }
        try {
            d e10 = d.e(b(qVar, options2, jVar, bVar2, hVar, z10, i10, i11, booleanValue, bVar), this.f32189a);
            f(options2);
            synchronized (arrayDeque) {
                arrayDeque.offer(options2);
            }
            this.f32191c.put(bArr);
            return e10;
        } catch (Throwable th2) {
            f(options2);
            ArrayDeque arrayDeque2 = f32188k;
            synchronized (arrayDeque2) {
                arrayDeque2.offer(options2);
                this.f32191c.put(bArr);
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0513 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap b(q qVar, BitmapFactory.Options options, j jVar, k6.b bVar, k6.h hVar, boolean z10, int i10, int i11, boolean z11, b bVar2) {
        int i12;
        boolean z12;
        int i13;
        String str;
        String str2;
        String str3;
        int i14;
        int i15;
        int i16;
        boolean z13;
        String str4;
        boolean z14;
        boolean z15;
        int i17;
        boolean z16;
        String str5;
        int i18;
        Bitmap c10;
        Bitmap e10;
        ColorSpace colorSpace;
        Bitmap.Config config;
        Bitmap.Config config2;
        int i19;
        int i20;
        int min;
        int floor;
        int floor2;
        int i21 = i10;
        int i22 = h7.f.f15608b;
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        options.inJustDecodeBounds = true;
        o6.d dVar = this.f32189a;
        c(qVar, options, bVar2, dVar);
        options.inJustDecodeBounds = false;
        int i23 = options.outWidth;
        int i24 = options.outHeight;
        String str6 = options.outMimeType;
        boolean z17 = (i23 == -1 || i24 == -1) ? false : z10;
        int a10 = qVar.a();
        switch (a10) {
            case 3:
            case 4:
                i12 = 180;
                break;
            case 5:
            case 6:
                i12 = 90;
                break;
            case 7:
            case 8:
                i12 = 270;
                break;
            default:
                i12 = 0;
                break;
        }
        int i25 = i12;
        switch (a10) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                z12 = true;
                break;
            default:
                z12 = false;
                break;
        }
        int i26 = Integer.MIN_VALUE;
        if (i21 == Integer.MIN_VALUE) {
            i21 = i25 == 90 || i25 == 270 ? i24 : i23;
            i26 = Integer.MIN_VALUE;
        }
        if (i11 == i26) {
            i13 = i25 == 90 || i25 == 270 ? i23 : i24;
        } else {
            i13 = i11;
        }
        ImageHeaderParser.ImageType d5 = qVar.d();
        String str7 = ", density: ";
        boolean z18 = z12;
        boolean z19 = z17;
        if (i23 > 0 && i24 > 0) {
            if (i25 == 90 || i25 == 270) {
                i20 = i23;
                i19 = i24;
            } else {
                i19 = i23;
                i20 = i24;
            }
            float b9 = jVar.b(i19, i20, i21, i13);
            if (b9 > 0.0f) {
                j.g a11 = jVar.a(i19, i20, i21, i13);
                if (a11 != null) {
                    float f10 = i19;
                    float f11 = i20;
                    int i27 = i13;
                    int i28 = i19 / ((int) ((b9 * f10) + 0.5d));
                    int i29 = i20 / ((int) ((b9 * f11) + 0.5d));
                    j.g gVar = j.g.MEMORY;
                    if (a11 == gVar) {
                        min = Math.max(i28, i29);
                    } else {
                        min = Math.min(i28, i29);
                    }
                    int max = Math.max(1, Integer.highestOneBit(min));
                    if (a11 == gVar && max < 1.0f / b9) {
                        max <<= 1;
                    }
                    options.inSampleSize = max;
                    if (d5 == ImageHeaderParser.ImageType.JPEG) {
                        float min2 = Math.min(max, 8);
                        floor = (int) Math.ceil(f10 / min2);
                        floor2 = (int) Math.ceil(f11 / min2);
                        int i30 = max / 8;
                        if (i30 > 0) {
                            floor /= i30;
                            floor2 /= i30;
                        }
                    } else if (d5 != ImageHeaderParser.ImageType.PNG && d5 != ImageHeaderParser.ImageType.PNG_A) {
                        if (d5 != ImageHeaderParser.ImageType.WEBP && d5 != ImageHeaderParser.ImageType.WEBP_A) {
                            if (i19 % max == 0 && i20 % max == 0) {
                                int i31 = i20 / max;
                                floor = i19 / max;
                                floor2 = i31;
                            } else {
                                options.inJustDecodeBounds = true;
                                c(qVar, options, bVar2, dVar);
                                options.inJustDecodeBounds = false;
                                floor = options.outWidth;
                                floor2 = options.outHeight;
                            }
                        } else {
                            float f12 = max;
                            floor = Math.round(f10 / f12);
                            floor2 = Math.round(f11 / f12);
                        }
                    } else {
                        float f13 = max;
                        floor = (int) Math.floor(f10 / f13);
                        floor2 = (int) Math.floor(f11 / f13);
                    }
                    i16 = i27;
                    double b10 = jVar.b(floor, floor2, i21, i16);
                    options.inTargetDensity = (int) (((b10 / (r14 / r6)) * ((int) ((((int) Math.round((b10 <= 1.0d ? b10 : 1.0d / b10) * 2.147483647E9d)) * b10) + 0.5d))) + 0.5d);
                    int round = (int) Math.round((b10 <= 1.0d ? b10 : 1.0d / b10) * 2.147483647E9d);
                    options.inDensity = round;
                    int i32 = options.inTargetDensity;
                    if (i32 > 0 && round > 0 && i32 != round) {
                        options.inScaled = true;
                    } else {
                        options.inTargetDensity = 0;
                        options.inDensity = 0;
                    }
                    str3 = "Downsampler";
                    if (Log.isLoggable(str3, 2)) {
                        str = "x";
                        i14 = i23;
                        i15 = i24;
                        StringBuilder j10 = androidx.activity.b.j("Calculate scaling, source: [", i14, str, i15, "], degreesToRotate: ");
                        j10.append(i25);
                        j10.append(", target: [");
                        j10.append(i21);
                        j10.append(str);
                        j10.append(i16);
                        j10.append("], power of two scaled: [");
                        j10.append(floor);
                        j10.append(str);
                        j10.append(floor2);
                        j10.append("], exact scale factor: ");
                        j10.append(b9);
                        j10.append(", power of 2 sample size: ");
                        j10.append(max);
                        j10.append(", adjusted scale factor: ");
                        j10.append(b10);
                        str2 = ", target density: ";
                        j10.append(str2);
                        j10.append(options.inTargetDensity);
                        str7 = ", density: ";
                        j10.append(str7);
                        j10.append(options.inDensity);
                        Log.v(str3, j10.toString());
                    } else {
                        str7 = ", density: ";
                        str2 = ", target density: ";
                        str = "x";
                        i14 = i23;
                        i15 = i24;
                    }
                } else {
                    throw new IllegalArgumentException("Cannot round with null rounding");
                }
            } else {
                throw new IllegalArgumentException("Cannot scale with factor: " + b9 + " from: " + jVar + ", source: [" + i23 + "x" + i24 + "], target: [" + i21 + "x" + i13 + "]");
            }
        } else {
            str = "x";
            str2 = ", target density: ";
            str3 = "Downsampler";
            i14 = i23;
            int i33 = i13;
            i15 = i24;
            i16 = i33;
            if (Log.isLoggable(str3, 3)) {
                Log.d(str3, "Unable to determine dimensions for: " + d5 + " with target [" + i21 + str + i16 + "]");
            }
        }
        boolean a12 = this.f32193e.a(i21, i16, z19, z18);
        if (a12) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            z13 = false;
            options.inMutable = false;
        } else {
            z13 = false;
        }
        if (!a12) {
            str4 = str7;
            if (bVar != k6.b.PREFER_ARGB_8888) {
                try {
                    z14 = qVar.d().hasAlpha();
                } catch (IOException e11) {
                    if (Log.isLoggable(str3, 3)) {
                        Log.d(str3, "Cannot determine whether the image has alpha or not from header, format " + bVar, e11);
                    }
                    z14 = z13;
                }
                Bitmap.Config config3 = z14 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
                options.inPreferredConfig = config3;
                if (config3 == Bitmap.Config.RGB_565) {
                    z15 = true;
                    options.inDither = true;
                }
            } else {
                z15 = true;
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            }
            i17 = options.inSampleSize;
            if (i14 >= 0 || i15 < 0 || !z11) {
                int i34 = options.inTargetDensity;
                float f14 = !((i34 > 0 || (i18 = options.inDensity) <= 0 || i34 == i18) ? z13 : z15) ? i34 / options.inDensity : 1.0f;
                float f15 = i17;
                z16 = z15;
                str5 = str2;
                int ceil = (int) Math.ceil(i14 / f15);
                int ceil2 = (int) Math.ceil(i15 / f15);
                int round2 = Math.round(ceil * f14);
                int round3 = Math.round(ceil2 * f14);
                if (Log.isLoggable(str3, 2)) {
                    StringBuilder j11 = androidx.activity.b.j("Calculated target [", round2, str, round3, "] for source [");
                    j11.append(i14);
                    j11.append(str);
                    j11.append(i15);
                    j11.append("], sampleSize: ");
                    j11.append(i17);
                    j11.append(", targetDensity: ");
                    j11.append(options.inTargetDensity);
                    j11.append(str4);
                    j11.append(options.inDensity);
                    j11.append(", density multiplier: ");
                    j11.append(f14);
                    Log.v(str3, j11.toString());
                }
                i21 = round2;
                i16 = round3;
            } else {
                z16 = z15;
                str5 = str2;
            }
            if (i21 > 0 && i16 > 0 && (config = options.inPreferredConfig) != Bitmap.Config.HARDWARE) {
                config2 = options.outConfig;
                if (config2 != null) {
                    config = config2;
                }
                options.inBitmap = dVar.c(i21, i16, config);
            }
            options.inPreferredColorSpace = ColorSpace.get(!((hVar == k6.h.DISPLAY_P3 || (colorSpace = options.outColorSpace) == null || !colorSpace.isWideGamut()) ? z13 : z16) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
            String str8 = str;
            c10 = c(qVar, options, bVar2, dVar);
            bVar2.a(c10, dVar);
            if (Log.isLoggable(str3, 2)) {
                StringBuilder sb2 = new StringBuilder("Decoded ");
                sb2.append(d(c10));
                sb2.append(" from [");
                sb2.append(i14);
                sb2.append(str8);
                sb2.append(i15);
                a2.p.q(sb2, "] ", str6, " with inBitmap ");
                sb2.append(d(options.inBitmap));
                sb2.append(" for [");
                sb2.append(i10);
                sb2.append(str8);
                sb2.append(i11);
                sb2.append("], sample size: ");
                sb2.append(options.inSampleSize);
                sb2.append(str4);
                sb2.append(options.inDensity);
                sb2.append(str5);
                sb2.append(options.inTargetDensity);
                sb2.append(", thread: ");
                sb2.append(Thread.currentThread().getName());
                sb2.append(", duration: ");
                sb2.append(h7.f.a(elapsedRealtimeNanos));
                Log.v(str3, sb2.toString());
            }
            if (c10 != null) {
                return null;
            }
            c10.setDensity(this.f32190b.densityDpi);
            switch (a10) {
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    z13 = z16;
                    break;
            }
            if (z13) {
                Matrix matrix = new Matrix();
                switch (a10) {
                    case 2:
                        matrix.setScale(-1.0f, 1.0f);
                        break;
                    case 3:
                        matrix.setRotate(180.0f);
                        break;
                    case 4:
                        matrix.setRotate(180.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 5:
                        matrix.setRotate(90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 6:
                        matrix.setRotate(90.0f);
                        break;
                    case 7:
                        matrix.setRotate(-90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 8:
                        matrix.setRotate(-90.0f);
                        break;
                }
                RectF rectF = new RectF(0.0f, 0.0f, c10.getWidth(), c10.getHeight());
                matrix.mapRect(rectF);
                e10 = dVar.e(Math.round(rectF.width()), Math.round(rectF.height()), c10.getConfig() != null ? c10.getConfig() : Bitmap.Config.ARGB_8888);
                matrix.postTranslate(-rectF.left, -rectF.top);
                e10.setHasAlpha(c10.hasAlpha());
                w.a(c10, e10, matrix);
            } else {
                e10 = c10;
            }
            if (c10.equals(e10)) {
                return e10;
            }
            dVar.d(c10);
            return e10;
        }
        str4 = str7;
        z15 = true;
        i17 = options.inSampleSize;
        if (i14 >= 0) {
        }
        int i342 = options.inTargetDensity;
        if (!((i342 > 0 || (i18 = options.inDensity) <= 0 || i342 == i18) ? z13 : z15)) {
        }
        float f152 = i17;
        z16 = z15;
        str5 = str2;
        int ceil3 = (int) Math.ceil(i14 / f152);
        int ceil22 = (int) Math.ceil(i15 / f152);
        int round22 = Math.round(ceil3 * f14);
        int round32 = Math.round(ceil22 * f14);
        if (Log.isLoggable(str3, 2)) {
        }
        i21 = round22;
        i16 = round32;
        if (i21 > 0) {
            config2 = options.outConfig;
            if (config2 != null) {
            }
            options.inBitmap = dVar.c(i21, i16, config);
        }
        options.inPreferredColorSpace = ColorSpace.get(!((hVar == k6.h.DISPLAY_P3 || (colorSpace = options.outColorSpace) == null || !colorSpace.isWideGamut()) ? z13 : z16) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
        String str82 = str;
        c10 = c(qVar, options, bVar2, dVar);
        bVar2.a(c10, dVar);
        if (Log.isLoggable(str3, 2)) {
        }
        if (c10 != null) {
        }
    }

    /* compiled from: Downsampler.java */
    /* loaded from: classes.dex */
    public class a implements b {
        @Override // u6.k.b
        public final void b() {
        }

        @Override // u6.k.b
        public final void a(Bitmap bitmap, o6.d dVar) {
        }
    }
}
