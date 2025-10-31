package com.journeyapps.barcodescanner;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.AttributeSet;
import com.uniqlo.sg.catalogue.R;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import sh.m;
import ui.c;
import ui.g;
import ui.h;
import ui.i;
import ui.j;
import ui.k;
import ui.l;

/* loaded from: classes2.dex */
public class BarcodeView extends com.journeyapps.barcodescanner.a {
    public b I;
    public ui.a J;
    public j K;
    public h L;
    public Handler M;

    /* loaded from: classes2.dex */
    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            ui.a aVar;
            int i10 = message.what;
            BarcodeView barcodeView = BarcodeView.this;
            if (i10 == R.id.zxing_decode_succeeded) {
                c cVar = (c) message.obj;
                if (cVar != null && (aVar = barcodeView.J) != null) {
                    b bVar = barcodeView.I;
                    b bVar2 = b.NONE;
                    if (bVar != bVar2) {
                        aVar.b(cVar);
                        if (barcodeView.I == b.SINGLE) {
                            barcodeView.getClass();
                            barcodeView.I = bVar2;
                            barcodeView.J = null;
                            barcodeView.j();
                        }
                    }
                }
                return true;
            }
            if (i10 == R.id.zxing_decode_failed) {
                return true;
            }
            if (i10 == R.id.zxing_possible_result_points) {
                List<m> list = (List) message.obj;
                ui.a aVar2 = barcodeView.J;
                if (aVar2 != null && barcodeView.I != b.NONE) {
                    aVar2.a(list);
                }
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes2.dex */
    public enum b {
        NONE,
        SINGLE,
        CONTINUOUS
    }

    public BarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.I = b.NONE;
        this.J = null;
        a aVar = new a();
        this.L = new k();
        this.M = new Handler(aVar);
    }

    @Override // com.journeyapps.barcodescanner.a
    public final void c() {
        j();
        super.c();
    }

    @Override // com.journeyapps.barcodescanner.a
    public final void d() {
        i();
    }

    public h getDecoderFactory() {
        return this.L;
    }

    public final g h() {
        g gVar;
        if (this.L == null) {
            this.L = new k();
        }
        i iVar = new i();
        HashMap hashMap = new HashMap();
        hashMap.put(sh.b.NEED_RESULT_POINT_CALLBACK, iVar);
        k kVar = (k) this.L;
        kVar.getClass();
        EnumMap enumMap = new EnumMap(sh.b.class);
        enumMap.putAll(hashMap);
        Map<sh.b, ?> map = kVar.f32620b;
        if (map != null) {
            enumMap.putAll(map);
        }
        Collection<sh.a> collection = kVar.f32619a;
        if (collection != null) {
            enumMap.put((EnumMap) sh.b.POSSIBLE_FORMATS, (sh.b) collection);
        }
        String str = kVar.f32621c;
        if (str != null) {
            enumMap.put((EnumMap) sh.b.CHARACTER_SET, (sh.b) str);
        }
        sh.g gVar2 = new sh.g();
        gVar2.d(enumMap);
        int i10 = kVar.f32622d;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    gVar = new g(gVar2);
                } else {
                    gVar = new ui.m(gVar2);
                }
            } else {
                gVar = new l(gVar2);
            }
        } else {
            gVar = new g(gVar2);
        }
        iVar.f32607a = gVar;
        return gVar;
    }

    public final void i() {
        j();
        if (this.I != b.NONE && this.f10533i) {
            j jVar = new j(getCameraInstance(), h(), this.M);
            this.K = jVar;
            jVar.f32613f = getPreviewFramingRect();
            j jVar2 = this.K;
            jVar2.getClass();
            ac.g.F();
            HandlerThread handlerThread = new HandlerThread("j");
            jVar2.f32609b = handlerThread;
            handlerThread.start();
            jVar2.f32610c = new Handler(jVar2.f32609b.getLooper(), jVar2.f32615i);
            jVar2.f32614g = true;
            jVar2.a();
        }
    }

    public final void j() {
        j jVar = this.K;
        if (jVar != null) {
            jVar.getClass();
            ac.g.F();
            synchronized (jVar.h) {
                jVar.f32614g = false;
                jVar.f32610c.removeCallbacksAndMessages(null);
                jVar.f32609b.quit();
            }
            this.K = null;
        }
    }

    public void setDecoderFactory(h hVar) {
        ac.g.F();
        this.L = hVar;
        j jVar = this.K;
        if (jVar != null) {
            jVar.f32611d = h();
        }
    }
}
