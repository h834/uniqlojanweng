package l0;

import a3.j;
import ag.i;
import ag.x;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.graphics.YuvImage;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import android.util.Pair;
import android.view.Surface;
import android.view.View;
import androidx.media3.exoplayer.drm.b;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;
import androidx.media3.exoplayer.source.i;
import androidx.media3.exoplayer.source.m;
import androidx.media3.exoplayer.source.n;
import b3.d0;
import d2.y;
import h1.o;
import h2.a1;
import i.q;
import ij.at;
import ij.iw;
import io.b;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ko.t;
import kotlin.jvm.internal.Intrinsics;
import l0.f;
import se.h;
import ui.s;
import z2.l;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22018a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22019b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22020c;

    public /* synthetic */ g(int i10, Object obj, Object obj2) {
        this.f22018a = i10;
        this.f22019b = obj;
        this.f22020c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 bVar;
        int i10 = this.f22018a;
        int i11 = 1;
        String str = null;
        int i12 = 0;
        int i13 = 0;
        r7 = false;
        boolean z10 = false;
        Object obj = this.f22020c;
        Object obj2 = this.f22019b;
        switch (i10) {
            case 0:
                ((f.e) obj2).d((Typeface) obj);
                return;
            case 1:
                Pair pair = (Pair) obj;
                a1.this.h.n0(((Integer) pair.first).intValue(), (i.b) pair.second);
                return;
            case 2:
                b.a aVar = (b.a) obj2;
                ((androidx.media3.exoplayer.drm.b) obj).n0(aVar.f4653a, aVar.f4654b);
                return;
            case 3:
                m mVar = (m) obj2;
                d0 d0Var = (d0) obj;
                if (mVar.f5096z == null) {
                    bVar = d0Var;
                } else {
                    bVar = new d0.b(-9223372036854775807L);
                }
                mVar.G = bVar;
                mVar.H = d0Var.j();
                if (!mVar.N && d0Var.j() == -9223372036854775807L) {
                    z10 = true;
                }
                mVar.I = z10;
                if (z10) {
                    i11 = 7;
                }
                mVar.J = i11;
                ((n) mVar.f5086i).y(mVar.H, d0Var.e(), mVar.I);
                if (!mVar.D) {
                    mVar.z();
                    return;
                }
                return;
            case 4:
                x.k(obj2);
                int i14 = AdsMediaSource.f5001s;
                throw null;
            case 5:
                l.a aVar2 = (l.a) obj2;
                aVar2.getClass();
                int i15 = y.f11361a;
                aVar2.f37956b.b((androidx.media3.common.y) obj);
                return;
            case 6:
                a3.j jVar = (a3.j) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                SurfaceTexture surfaceTexture2 = jVar.f226i;
                Surface surface = jVar.f227p;
                Surface surface2 = new Surface(surfaceTexture);
                jVar.f226i = surfaceTexture;
                jVar.f227p = surface2;
                Iterator<j.b> it = jVar.f220a.iterator();
                while (it.hasNext()) {
                    it.next().y(surface2);
                }
                if (surfaceTexture2 != null) {
                    surfaceTexture2.release();
                }
                if (surface != null) {
                    surface.release();
                    return;
                }
                return;
            case 7:
                n4.l this$0 = (n4.l) obj2;
                String sql = (String) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(sql, "$sql");
                this$0.getClass();
                throw null;
            case 8:
                ((nf.b) ((Map.Entry) obj2).getKey()).a((nf.a) obj);
                return;
            case 9:
                se.a aVar3 = (se.a) obj2;
                Runnable runnable = (Runnable) obj;
                Process.setThreadPriority(aVar3.f30720c);
                StrictMode.ThreadPolicy threadPolicy = aVar3.f30721d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 10:
                h.b bVar2 = (h.b) obj;
                try {
                    ((Runnable) obj2).run();
                    return;
                } catch (Exception e10) {
                    se.h.this.p(e10);
                    throw e10;
                }
            case 11:
                ze.l lVar = (ze.l) obj2;
                lVar.f38356a.h(lVar.f38358c, (List) obj);
                return;
            case 12:
                ((i.b) obj2).getClass();
                throw null;
            case 13:
                wg.c cVar = (wg.c) obj2;
                rg.a aVar4 = wg.c.f34242f;
                yg.b b9 = cVar.b((com.google.firebase.perf.util.k) obj);
                if (b9 != null) {
                    cVar.f34244b.add(b9);
                    return;
                }
                return;
            case 14:
                ((eh.f) obj2).a((eh.e) obj);
                return;
            case 15:
                ui.c cVar2 = (ui.c) obj;
                com.journeyapps.barcodescanner.b bVar3 = com.journeyapps.barcodescanner.b.this;
                boolean z11 = bVar3.f10552d;
                Activity activity = bVar3.f10549a;
                if (z11) {
                    s sVar = cVar2.f32600b;
                    ui.n nVar = sVar.f32634a;
                    Rect rect = new Rect(0, 0, nVar.f32625b, nVar.f32626c);
                    YuvImage yuvImage = new YuvImage(nVar.f32624a, sVar.f32635b, nVar.f32625b, nVar.f32626c, null);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    yuvImage.compressToJpeg(rect, 90, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = 2;
                    Bitmap decodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
                    int i16 = sVar.f32636c;
                    if (i16 != 0) {
                        Matrix matrix = new Matrix();
                        matrix.postRotate(i16);
                        decodeByteArray = Bitmap.createBitmap(decodeByteArray, 0, 0, decodeByteArray.getWidth(), decodeByteArray.getHeight(), matrix, false);
                    }
                    try {
                        File createTempFile = File.createTempFile("barcodeimage", ".jpg", activity.getCacheDir());
                        FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
                        decodeByteArray.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                        fileOutputStream.close();
                        str = createTempFile.getAbsolutePath();
                    } catch (IOException e11) {
                        Log.w("b", "Unable to create temporary file and store bitmap! " + e11);
                    }
                }
                Intent intent = new Intent("com.google.zxing.client.android.SCAN");
                intent.addFlags(524288);
                intent.putExtra("SCAN_RESULT", cVar2.f32599a.f30819a);
                sh.k kVar = cVar2.f32599a;
                intent.putExtra("SCAN_RESULT_FORMAT", kVar.f30822d.toString());
                byte[] bArr = kVar.f30820b;
                if (bArr != null && bArr.length > 0) {
                    intent.putExtra("SCAN_RESULT_BYTES", bArr);
                }
                Map<sh.l, Object> map = kVar.f30823e;
                if (map != null) {
                    sh.l lVar2 = sh.l.UPC_EAN_EXTENSION;
                    if (map.containsKey(lVar2)) {
                        intent.putExtra("SCAN_RESULT_UPC_EAN_EXTENSION", map.get(lVar2).toString());
                    }
                    Number number = (Number) map.get(sh.l.ORIENTATION);
                    if (number != null) {
                        intent.putExtra("SCAN_RESULT_ORIENTATION", number.intValue());
                    }
                    String str2 = (String) map.get(sh.l.ERROR_CORRECTION_LEVEL);
                    if (str2 != null) {
                        intent.putExtra("SCAN_RESULT_ERROR_CORRECTION_LEVEL", str2);
                    }
                    Iterable iterable = (Iterable) map.get(sh.l.BYTE_SEGMENTS);
                    if (iterable != null) {
                        Iterator it2 = iterable.iterator();
                        while (it2.hasNext()) {
                            intent.putExtra("SCAN_RESULT_BYTE_SEGMENTS_" + i13, (byte[]) it2.next());
                            i13++;
                        }
                    }
                }
                if (str != null) {
                    intent.putExtra("SCAN_RESULT_IMAGE_PATH", str);
                }
                activity.setResult(-1, intent);
                bVar3.a();
                return;
            case 16:
                vi.c cVar3 = (vi.c) obj2;
                vi.k kVar2 = (vi.k) obj;
                if (!cVar3.f33457f) {
                    Log.d("c", "Camera is closed, not requesting preview");
                    return;
                } else {
                    cVar3.f33452a.b(new q(16, cVar3, kVar2));
                    return;
                }
            case 17:
                io.b this$02 = (io.b) obj2;
                View anchor = (View) obj;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(anchor, "$anchor");
                int i17 = b.C0240b.f17163a[this$02.f17162c.ordinal()];
                aj.h hVar = this$02.f17161b;
                if (i17 != 1) {
                    if (i17 == 2) {
                        hVar.getClass();
                        Intrinsics.checkNotNullParameter(anchor, "anchor");
                        View[] viewArr = {anchor};
                        if (hVar.i(anchor)) {
                            anchor.post(new aj.k(hVar, anchor, viewArr, hVar, anchor, 0, 0));
                            return;
                        } else {
                            hVar.f1032b.getClass();
                            return;
                        }
                    }
                    return;
                }
                aj.h.v(hVar, anchor);
                return;
            case 18:
                iw viewBinding = (iw) obj2;
                t.g this$03 = (t.g) obj;
                int i18 = t.g.f21746e;
                Intrinsics.checkNotNullParameter(viewBinding, "$viewBinding");
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                this$03.f21747d.f38760g1 = viewBinding.C.getHeight();
                return;
            default:
                at viewBinding2 = (at) obj2;
                mo.s this$04 = (mo.s) obj;
                int i19 = mo.s.f23430l;
                Intrinsics.checkNotNullParameter(viewBinding2, "$viewBinding");
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                int height = viewBinding2.E.getHeight();
                o<Integer> oVar = this$04.f23434g.E1;
                Integer num = (Integer) lj.g.a(oVar);
                if (num != null) {
                    i12 = num.intValue() + height;
                }
                oVar.s(Integer.valueOf(i12));
                return;
        }
    }
}
