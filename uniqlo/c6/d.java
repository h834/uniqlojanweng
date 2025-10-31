package c6;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.util.HashSet;
import u5.k;
import u5.n;
import x5.o;

/* compiled from: ImageLayer.java */
/* loaded from: classes.dex */
public final class d extends b {

    /* renamed from: w, reason: collision with root package name */
    public final v5.a f7172w;

    /* renamed from: x, reason: collision with root package name */
    public final Rect f7173x;

    /* renamed from: y, reason: collision with root package name */
    public final Rect f7174y;

    /* renamed from: z, reason: collision with root package name */
    public o f7175z;

    public d(u5.i iVar, e eVar) {
        super(iVar, eVar);
        this.f7172w = new v5.a(3);
        this.f7173x = new Rect();
        this.f7174y = new Rect();
    }

    @Override // c6.b, z5.f
    public final void c(h6.c cVar, Object obj) {
        super.c(cVar, obj);
        if (obj == n.C) {
            if (cVar == null) {
                this.f7175z = null;
            } else {
                this.f7175z = new o(cVar, null);
            }
        }
    }

    @Override // c6.b, w5.d
    public final void d(RectF rectF, Matrix matrix, boolean z10) {
        super.d(rectF, matrix, z10);
        if (q() != null) {
            rectF.set(0.0f, 0.0f, g6.g.c() * r3.getWidth(), g6.g.c() * r3.getHeight());
            this.f7155l.mapRect(rectF);
        }
    }

    @Override // c6.b
    public final void k(@NonNull Canvas canvas, Matrix matrix, int i10) {
        Bitmap q10 = q();
        if (q10 != null && !q10.isRecycled()) {
            float c10 = g6.g.c();
            v5.a aVar = this.f7172w;
            aVar.setAlpha(i10);
            o oVar = this.f7175z;
            if (oVar != null) {
                aVar.setColorFilter((ColorFilter) oVar.f());
            }
            canvas.save();
            canvas.concat(matrix);
            int width = q10.getWidth();
            int height = q10.getHeight();
            Rect rect = this.f7173x;
            rect.set(0, 0, width, height);
            int width2 = (int) (q10.getWidth() * c10);
            int height2 = (int) (q10.getHeight() * c10);
            Rect rect2 = this.f7174y;
            rect2.set(0, 0, width2, height2);
            canvas.drawBitmap(q10, rect, rect2, aVar);
            canvas.restore();
        }
    }

    public final Bitmap q() {
        y5.b bVar;
        Context context;
        boolean z10;
        Bitmap bitmap;
        String str = this.f7157n.f7182g;
        u5.i iVar = this.f7156m;
        if (iVar.getCallback() == null) {
            bVar = null;
        } else {
            y5.b bVar2 = iVar.f32087q;
            if (bVar2 != null) {
                Drawable.Callback callback = iVar.getCallback();
                if (callback != null && (callback instanceof View)) {
                    context = ((View) callback).getContext();
                } else {
                    context = null;
                }
                Context context2 = bVar2.f36659a;
                if ((context == null && context2 == null) || context2.equals(context)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    iVar.f32087q = null;
                }
            }
            if (iVar.f32087q == null) {
                iVar.f32087q = new y5.b(iVar.getCallback(), iVar.f32088r, iVar.f32080b.f32053d);
            }
            bVar = iVar.f32087q;
        }
        if (bVar == null) {
            return null;
        }
        String str2 = bVar.f36660b;
        k kVar = bVar.f36661c.get(str);
        if (kVar == null) {
            return null;
        }
        Bitmap bitmap2 = kVar.f32127d;
        if (bitmap2 != null) {
            return bitmap2;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        String str3 = kVar.f32126c;
        if (str3.startsWith("data:") && str3.indexOf("base64,") > 0) {
            try {
                byte[] decode = Base64.decode(str3.substring(str3.indexOf(44) + 1), 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length, options);
                synchronized (y5.b.f36658d) {
                    bVar.f36661c.get(str).f32127d = decodeByteArray;
                }
                return decodeByteArray;
            } catch (IllegalArgumentException e10) {
                g6.c.f14630a.getClass();
                HashSet hashSet = g6.b.f14629a;
                if (hashSet.contains("data URL did not have correct base64 format.")) {
                    return null;
                }
                Log.w("LOTTIE", "data URL did not have correct base64 format.", e10);
                hashSet.add("data URL did not have correct base64 format.");
                return null;
            }
        }
        try {
            if (!TextUtils.isEmpty(str2)) {
                Bitmap decodeStream = BitmapFactory.decodeStream(bVar.f36659a.getAssets().open(str2 + str3), null, options);
                int i10 = kVar.f32124a;
                int i11 = kVar.f32125b;
                PathMeasure pathMeasure = g6.g.f14642a;
                if (decodeStream.getWidth() == i10 && decodeStream.getHeight() == i11) {
                    bitmap = decodeStream;
                } else {
                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeStream, i10, i11, true);
                    decodeStream.recycle();
                    bitmap = createScaledBitmap;
                }
                synchronized (y5.b.f36658d) {
                    bVar.f36661c.get(str).f32127d = bitmap;
                }
                return bitmap;
            }
            throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
        } catch (IOException e11) {
            g6.c.f14630a.getClass();
            HashSet hashSet2 = g6.b.f14629a;
            if (hashSet2.contains("Unable to open asset.")) {
                return null;
            }
            Log.w("LOTTIE", "Unable to open asset.", e11);
            hashSet2.add("Unable to open asset.");
            return null;
        }
    }
}
