package ui;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.Iterator;
import yb.q3;

/* compiled from: DecoderThread.java */
/* loaded from: classes2.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final vi.c f32608a;

    /* renamed from: b, reason: collision with root package name */
    public HandlerThread f32609b;

    /* renamed from: c, reason: collision with root package name */
    public Handler f32610c;

    /* renamed from: d, reason: collision with root package name */
    public g f32611d;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f32612e;

    /* renamed from: f, reason: collision with root package name */
    public Rect f32613f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f32614g = false;
    public final Object h = new Object();

    /* renamed from: i, reason: collision with root package name */
    public final a f32615i = new a();

    /* renamed from: j, reason: collision with root package name */
    public final b f32616j = new b();

    /* compiled from: DecoderThread.java */
    /* loaded from: classes2.dex */
    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            n nVar;
            sh.i iVar;
            sh.k a10;
            int i10 = message.what;
            j jVar = j.this;
            if (i10 == R.id.zxing_decode) {
                s sVar = (s) message.obj;
                jVar.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                Rect rect = jVar.f32613f;
                sVar.f32637d = rect;
                sh.k kVar = null;
                n nVar2 = sVar.f32634a;
                if (rect == null) {
                    iVar = null;
                } else {
                    byte[] bArr = nVar2.f32624a;
                    int i11 = sVar.f32636c;
                    int i12 = nVar2.f32626c;
                    int i13 = nVar2.f32625b;
                    if (i11 != 90) {
                        if (i11 != 180) {
                            if (i11 != 270) {
                                nVar = nVar2;
                            } else {
                                int i14 = i13 * i12;
                                byte[] bArr2 = new byte[i14];
                                int i15 = i14 - 1;
                                for (int i16 = 0; i16 < i13; i16++) {
                                    for (int i17 = i12 - 1; i17 >= 0; i17--) {
                                        bArr2[i15] = bArr[(i17 * i13) + i16];
                                        i15--;
                                    }
                                }
                                nVar = new n(bArr2, i12, i13);
                            }
                        } else {
                            int i18 = i13 * i12;
                            byte[] bArr3 = new byte[i18];
                            int i19 = i18 - 1;
                            for (int i20 = 0; i20 < i18; i20++) {
                                bArr3[i19] = bArr[i20];
                                i19--;
                            }
                            nVar = new n(bArr3, i13, i12);
                        }
                    } else {
                        byte[] bArr4 = new byte[i13 * i12];
                        int i21 = 0;
                        for (int i22 = 0; i22 < i13; i22++) {
                            for (int i23 = i12 - 1; i23 >= 0; i23--) {
                                bArr4[i21] = bArr[(i23 * i13) + i22];
                                i21++;
                            }
                        }
                        nVar = new n(bArr4, i12, i13);
                    }
                    Rect rect2 = sVar.f32637d;
                    int width = rect2.width() / 1;
                    int height = rect2.height() / 1;
                    int i24 = rect2.top;
                    byte[] bArr5 = new byte[width * height];
                    int i25 = nVar.f32625b;
                    int i26 = (i24 * i25) + rect2.left;
                    for (int i27 = 0; i27 < height; i27++) {
                        System.arraycopy(nVar.f32624a, i26, bArr5, i27 * width, width);
                        i26 += i25;
                    }
                    iVar = new sh.i(bArr5, width, height, width, height);
                }
                if (iVar != null) {
                    g gVar = jVar.f32611d;
                    q3 b9 = gVar.b(iVar);
                    sh.j jVar2 = gVar.f32605a;
                    gVar.f32606b.clear();
                    try {
                        if (jVar2 instanceof sh.g) {
                            sh.g gVar2 = (sh.g) jVar2;
                            if (gVar2.f30814b == null) {
                                gVar2.d(null);
                            }
                            a10 = gVar2.c(b9);
                        } else {
                            a10 = jVar2.a(b9);
                        }
                        kVar = a10;
                    } catch (Exception unused) {
                    } catch (Throwable th2) {
                        jVar2.reset();
                        throw th2;
                    }
                    jVar2.reset();
                }
                Handler handler = jVar.f32612e;
                if (kVar != null) {
                    Log.d("j", "Found barcode in " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
                    if (handler != null) {
                        Message obtain = Message.obtain(handler, R.id.zxing_decode_succeeded, new c(kVar, sVar));
                        obtain.setData(new Bundle());
                        obtain.sendToTarget();
                    }
                } else if (handler != null) {
                    Message.obtain(handler, R.id.zxing_decode_failed).sendToTarget();
                }
                if (handler != null) {
                    g gVar3 = jVar.f32611d;
                    gVar3.getClass();
                    ArrayList arrayList = new ArrayList(gVar3.f32606b);
                    ArrayList arrayList2 = new ArrayList(arrayList.size());
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        sh.m mVar = (sh.m) it.next();
                        float f10 = 1;
                        float f11 = mVar.f30824a * f10;
                        Rect rect3 = sVar.f32637d;
                        float f12 = f11 + rect3.left;
                        float f13 = (mVar.f30825b * f10) + rect3.top;
                        if (sVar.f32638e) {
                            f12 = nVar2.f32625b - f12;
                        }
                        arrayList2.add(new sh.m(f12, f13));
                    }
                    Message.obtain(handler, R.id.zxing_possible_result_points, arrayList2).sendToTarget();
                }
                jVar.a();
                return true;
            }
            if (i10 == R.id.zxing_preview_failed) {
                jVar.a();
                return true;
            }
            return true;
        }
    }

    /* compiled from: DecoderThread.java */
    /* loaded from: classes2.dex */
    public class b implements vi.k {
        public b() {
        }
    }

    public j(vi.c cVar, g gVar, Handler handler) {
        ac.g.F();
        this.f32608a = cVar;
        this.f32611d = gVar;
        this.f32612e = handler;
    }

    public final void a() {
        vi.c cVar = this.f32608a;
        cVar.h.post(new l0.g(16, cVar, this.f32616j));
    }
}
