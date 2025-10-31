package ui;

import android.graphics.Bitmap;
import com.google.zxing.WriterException;
import java.util.HashMap;

/* compiled from: BarcodeEncoder.java */
/* loaded from: classes2.dex */
public final class b {
    public static Bitmap a(String str, sh.a aVar, int i10, int i11, HashMap hashMap) {
        int i12;
        try {
            zh.b e10 = new sh.h().e(str, aVar, i10, i11, hashMap);
            int i13 = e10.f38384a;
            int i14 = e10.f38385b;
            int[] iArr = new int[i13 * i14];
            for (int i15 = 0; i15 < i14; i15++) {
                int i16 = i15 * i13;
                for (int i17 = 0; i17 < i13; i17++) {
                    int i18 = i16 + i17;
                    if (e10.c(i17, i15)) {
                        i12 = -16777216;
                    } else {
                        i12 = -1;
                    }
                    iArr[i18] = i12;
                }
            }
            Bitmap createBitmap = Bitmap.createBitmap(i13, i14, Bitmap.Config.ARGB_8888);
            createBitmap.setPixels(iArr, 0, i13, 0, 0, i13, i14);
            return createBitmap;
        } catch (WriterException e11) {
            throw e11;
        } catch (Exception e12) {
            throw new WriterException(e12);
        }
    }
}
