package xr;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RSRuntimeException;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import java.lang.reflect.Array;

/* compiled from: Blur.java */
/* loaded from: classes2.dex */
public final class a {
    public static Bitmap a(Context context, Bitmap bitmap, b bVar) {
        boolean z10;
        int[] iArr;
        b bVar2 = bVar;
        int i10 = bVar2.f36366a;
        int i11 = bVar2.f36369d;
        int i12 = i10 / i11;
        int i13 = bVar2.f36367b / i11;
        int[] iArr2 = {i12, i13};
        int i14 = 0;
        while (true) {
            if (i14 < 2) {
                if (iArr2[i14] == 0) {
                    z10 = true;
                    break;
                }
                i14++;
            } else {
                z10 = false;
                break;
            }
        }
        Bitmap bitmap2 = null;
        if (z10) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(i12, i13, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float f10 = 1.0f / bVar2.f36369d;
        canvas.scale(f10, f10);
        Paint paint = new Paint();
        paint.setFlags(3);
        paint.setColorFilter(new PorterDuffColorFilter(bVar2.f36370e, PorterDuff.Mode.SRC_ATOP));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        try {
            b(context, createBitmap, bVar2.f36368c);
        } catch (RSRuntimeException unused) {
            int i15 = bVar2.f36368c;
            if (i15 >= 1) {
                int width = createBitmap.getWidth();
                int height = createBitmap.getHeight();
                int i16 = width * height;
                int[] iArr3 = new int[i16];
                createBitmap.getPixels(iArr3, 0, width, 0, 0, width, height);
                int i17 = width - 1;
                int i18 = height - 1;
                int i19 = i15 + i15 + 1;
                int[] iArr4 = new int[i16];
                int[] iArr5 = new int[i16];
                int[] iArr6 = new int[i16];
                int[] iArr7 = new int[Math.max(width, height)];
                int i20 = (i19 + 1) >> 1;
                int i21 = i20 * i20;
                int i22 = i21 * 256;
                int[] iArr8 = new int[i22];
                for (int i23 = 0; i23 < i22; i23++) {
                    iArr8[i23] = i23 / i21;
                }
                int[][] iArr9 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i19, 3);
                int i24 = i15 + 1;
                int i25 = 0;
                int i26 = 0;
                int i27 = 0;
                while (i25 < height) {
                    int i28 = -i15;
                    int i29 = 0;
                    int i30 = 0;
                    int i31 = 0;
                    int i32 = 0;
                    int i33 = 0;
                    int i34 = 0;
                    int i35 = 0;
                    int i36 = 0;
                    int i37 = 0;
                    while (i28 <= i15) {
                        Bitmap bitmap3 = createBitmap;
                        int i38 = height;
                        int i39 = iArr3[Math.min(i17, Math.max(i28, 0)) + i26];
                        int[] iArr10 = iArr9[i28 + i15];
                        iArr10[0] = (i39 & 16711680) >> 16;
                        iArr10[1] = (i39 & 65280) >> 8;
                        iArr10[2] = i39 & 255;
                        int abs = i24 - Math.abs(i28);
                        int i40 = iArr10[0];
                        i29 = (i40 * abs) + i29;
                        int i41 = iArr10[1];
                        i30 = (i41 * abs) + i30;
                        int i42 = iArr10[2];
                        i31 = (abs * i42) + i31;
                        if (i28 > 0) {
                            i35 += i40;
                            i36 += i41;
                            i37 += i42;
                        } else {
                            i32 += i40;
                            i33 += i41;
                            i34 += i42;
                        }
                        i28++;
                        height = i38;
                        createBitmap = bitmap3;
                    }
                    Bitmap bitmap4 = createBitmap;
                    int i43 = height;
                    int i44 = i15;
                    int i45 = 0;
                    while (i45 < width) {
                        iArr4[i26] = iArr8[i29];
                        iArr5[i26] = iArr8[i30];
                        iArr6[i26] = iArr8[i31];
                        int i46 = i29 - i32;
                        int i47 = i30 - i33;
                        int i48 = i31 - i34;
                        int[] iArr11 = iArr9[((i44 - i15) + i19) % i19];
                        int i49 = i32 - iArr11[0];
                        int i50 = i33 - iArr11[1];
                        int i51 = i34 - iArr11[2];
                        if (i25 == 0) {
                            iArr = iArr8;
                            iArr7[i45] = Math.min(i45 + i15 + 1, i17);
                        } else {
                            iArr = iArr8;
                        }
                        int i52 = iArr3[i27 + iArr7[i45]];
                        int i53 = (i52 & 16711680) >> 16;
                        iArr11[0] = i53;
                        int i54 = (i52 & 65280) >> 8;
                        iArr11[1] = i54;
                        int i55 = i52 & 255;
                        iArr11[2] = i55;
                        int i56 = i35 + i53;
                        int i57 = i36 + i54;
                        int i58 = i37 + i55;
                        i29 = i46 + i56;
                        i30 = i47 + i57;
                        i31 = i48 + i58;
                        i44 = (i44 + 1) % i19;
                        int[] iArr12 = iArr9[i44 % i19];
                        int i59 = iArr12[0];
                        i32 = i49 + i59;
                        int i60 = iArr12[1];
                        i33 = i50 + i60;
                        int i61 = iArr12[2];
                        i34 = i51 + i61;
                        i35 = i56 - i59;
                        i36 = i57 - i60;
                        i37 = i58 - i61;
                        i26++;
                        i45++;
                        iArr8 = iArr;
                    }
                    i27 += width;
                    i25++;
                    height = i43;
                    createBitmap = bitmap4;
                }
                Bitmap bitmap5 = createBitmap;
                int[] iArr13 = iArr8;
                int i62 = height;
                int i63 = 0;
                while (i63 < width) {
                    int i64 = -i15;
                    int i65 = i64 * width;
                    int i66 = 0;
                    int i67 = 0;
                    int i68 = 0;
                    int i69 = 0;
                    int i70 = 0;
                    int i71 = 0;
                    int i72 = 0;
                    int i73 = 0;
                    int i74 = 0;
                    while (i64 <= i15) {
                        int[] iArr14 = iArr7;
                        int max = Math.max(0, i65) + i63;
                        int[] iArr15 = iArr9[i64 + i15];
                        iArr15[0] = iArr4[max];
                        iArr15[1] = iArr5[max];
                        iArr15[2] = iArr6[max];
                        int abs2 = i24 - Math.abs(i64);
                        i66 = (iArr4[max] * abs2) + i66;
                        i67 = (iArr5[max] * abs2) + i67;
                        i68 = (iArr6[max] * abs2) + i68;
                        if (i64 > 0) {
                            i72 += iArr15[0];
                            i73 += iArr15[1];
                            i74 += iArr15[2];
                        } else {
                            i69 += iArr15[0];
                            i70 += iArr15[1];
                            i71 += iArr15[2];
                        }
                        if (i64 < i18) {
                            i65 += width;
                        }
                        i64++;
                        iArr7 = iArr14;
                    }
                    int[] iArr16 = iArr7;
                    int i75 = 0;
                    int i76 = i62;
                    int i77 = i63;
                    int i78 = i15;
                    while (i75 < i76) {
                        iArr3[i77] = (iArr3[i77] & (-16777216)) | (iArr13[i66] << 16) | (iArr13[i67] << 8) | iArr13[i68];
                        int i79 = i66 - i69;
                        int i80 = i67 - i70;
                        int i81 = i68 - i71;
                        int[] iArr17 = iArr9[((i78 - i15) + i19) % i19];
                        int i82 = i69 - iArr17[0];
                        int i83 = i70 - iArr17[1];
                        int i84 = i71 - iArr17[2];
                        int i85 = i15;
                        if (i63 == 0) {
                            iArr16[i75] = Math.min(i75 + i24, i18) * width;
                        }
                        int i86 = iArr16[i75] + i63;
                        int i87 = iArr4[i86];
                        iArr17[0] = i87;
                        int i88 = iArr5[i86];
                        iArr17[1] = i88;
                        int i89 = iArr6[i86];
                        iArr17[2] = i89;
                        int i90 = i72 + i87;
                        int i91 = i73 + i88;
                        int i92 = i74 + i89;
                        i66 = i79 + i90;
                        i67 = i80 + i91;
                        i68 = i81 + i92;
                        i78 = (i78 + 1) % i19;
                        int[] iArr18 = iArr9[i78];
                        int i93 = iArr18[0];
                        i69 = i82 + i93;
                        int i94 = iArr18[1];
                        i70 = i83 + i94;
                        int i95 = iArr18[2];
                        i71 = i84 + i95;
                        i72 = i90 - i93;
                        i73 = i91 - i94;
                        i74 = i92 - i95;
                        i77 += width;
                        i75++;
                        i15 = i85;
                    }
                    i63++;
                    i62 = i76;
                    iArr7 = iArr16;
                }
                bitmap5.setPixels(iArr3, 0, width, 0, 0, width, i62);
                bitmap2 = bitmap5;
            }
            bVar2 = bVar;
            createBitmap = bitmap2;
        }
        if (bVar2.f36369d == 1) {
            return createBitmap;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, bVar2.f36366a, bVar2.f36367b, true);
        createBitmap.recycle();
        return createScaledBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(Context context, Bitmap bitmap, int i10) {
        ScriptIntrinsicBlur scriptIntrinsicBlur;
        Allocation allocation;
        Allocation allocation2;
        RenderScript create;
        RenderScript renderScript = null;
        ScriptIntrinsicBlur scriptIntrinsicBlur2 = null;
        try {
            create = RenderScript.create(context);
            try {
                create.setMessageHandler(new RenderScript.RSMessageHandler());
                allocation = Allocation.createFromBitmap(create, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                try {
                    allocation2 = Allocation.createTyped(create, allocation.getType());
                } catch (Throwable th2) {
                    th = th2;
                    allocation2 = null;
                    renderScript = create;
                    scriptIntrinsicBlur = null;
                    if (renderScript != null) {
                        renderScript.destroy();
                    }
                    if (allocation != null) {
                        allocation.destroy();
                    }
                    if (allocation2 != null) {
                        allocation2.destroy();
                    }
                    if (scriptIntrinsicBlur != null) {
                        scriptIntrinsicBlur.destroy();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                allocation = null;
            }
        } catch (Throwable th4) {
            th = th4;
            scriptIntrinsicBlur = null;
            allocation = null;
            allocation2 = null;
        }
        try {
            scriptIntrinsicBlur2 = ScriptIntrinsicBlur.create(create, Element.U8_4(create));
            scriptIntrinsicBlur2.setInput(allocation);
            scriptIntrinsicBlur2.setRadius(i10);
            scriptIntrinsicBlur2.forEach(allocation2);
            allocation2.copyTo(bitmap);
            create.destroy();
            allocation.destroy();
            allocation2.destroy();
            scriptIntrinsicBlur2.destroy();
        } catch (Throwable th5) {
            th = th5;
            ScriptIntrinsicBlur scriptIntrinsicBlur3 = scriptIntrinsicBlur2;
            renderScript = create;
            scriptIntrinsicBlur = scriptIntrinsicBlur3;
            if (renderScript != null) {
            }
            if (allocation != null) {
            }
            if (allocation2 != null) {
            }
            if (scriptIntrinsicBlur != null) {
            }
            throw th;
        }
    }
}
