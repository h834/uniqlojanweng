package com.journeyapps.barcodescanner;

import a7.g;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.uniqlo.sg.catalogue.R;
import eb.a0;
import java.util.ArrayList;
import java.util.Iterator;
import ui.o;
import ui.p;
import ui.q;
import ui.r;
import vi.c;
import vi.f;
import vi.h;
import vi.i;
import vi.j;
import vi.m;

/* compiled from: CameraPreview.java */
/* loaded from: classes2.dex */
public class a extends ViewGroup {
    public static final /* synthetic */ int H = 0;
    public r A;
    public double B;
    public m C;
    public boolean D;
    public final SurfaceHolderCallbackC0132a E;
    public final c F;
    public final d G;

    /* renamed from: a, reason: collision with root package name */
    public vi.c f10527a;

    /* renamed from: b, reason: collision with root package name */
    public WindowManager f10528b;

    /* renamed from: c, reason: collision with root package name */
    public Handler f10529c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f10530d;

    /* renamed from: e, reason: collision with root package name */
    public SurfaceView f10531e;

    /* renamed from: f, reason: collision with root package name */
    public TextureView f10532f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f10533i;

    /* renamed from: p, reason: collision with root package name */
    public q f10534p;

    /* renamed from: q, reason: collision with root package name */
    public int f10535q;

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f10536r;

    /* renamed from: s, reason: collision with root package name */
    public h f10537s;

    /* renamed from: t, reason: collision with root package name */
    public vi.e f10538t;
    public r u;

    /* renamed from: v, reason: collision with root package name */
    public r f10539v;

    /* renamed from: w, reason: collision with root package name */
    public Rect f10540w;

    /* renamed from: x, reason: collision with root package name */
    public r f10541x;

    /* renamed from: y, reason: collision with root package name */
    public Rect f10542y;

    /* renamed from: z, reason: collision with root package name */
    public Rect f10543z;

    /* compiled from: CameraPreview.java */
    /* loaded from: classes2.dex */
    public class b implements Handler.Callback {
        public b() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            h hVar;
            int i10 = message.what;
            boolean z10 = true;
            a aVar = a.this;
            if (i10 == R.id.zxing_prewiew_size_ready) {
                r rVar = (r) message.obj;
                aVar.f10539v = rVar;
                r rVar2 = aVar.u;
                if (rVar2 != null) {
                    if (rVar != null && (hVar = aVar.f10537s) != null) {
                        Rect b9 = hVar.f33493c.b(rVar, hVar.f33491a);
                        if (b9.width() > 0 && b9.height() > 0) {
                            aVar.f10540w = b9;
                            Rect rect = new Rect(0, 0, rVar2.f32632a, rVar2.f32633b);
                            Rect rect2 = aVar.f10540w;
                            Rect rect3 = new Rect(rect);
                            rect3.intersect(rect2);
                            if (aVar.A != null) {
                                rect3.inset(Math.max(0, (rect3.width() - aVar.A.f32632a) / 2), Math.max(0, (rect3.height() - aVar.A.f32633b) / 2));
                            } else {
                                int min = (int) Math.min(rect3.width() * aVar.B, rect3.height() * aVar.B);
                                rect3.inset(min, min);
                                if (rect3.height() > rect3.width()) {
                                    rect3.inset(0, (rect3.height() - rect3.width()) / 2);
                                }
                            }
                            aVar.f10542y = rect3;
                            Rect rect4 = new Rect(aVar.f10542y);
                            Rect rect5 = aVar.f10540w;
                            rect4.offset(-rect5.left, -rect5.top);
                            int i11 = rect4.left;
                            int i12 = rVar.f32632a;
                            int width = (i11 * i12) / aVar.f10540w.width();
                            int i13 = rect4.top;
                            int i14 = rVar.f32633b;
                            Rect rect6 = new Rect(width, (i13 * i14) / aVar.f10540w.height(), (rect4.right * i12) / aVar.f10540w.width(), (rect4.bottom * i14) / aVar.f10540w.height());
                            aVar.f10543z = rect6;
                            if (rect6.width() > 0 && aVar.f10543z.height() > 0) {
                                aVar.G.a();
                            } else {
                                aVar.f10543z = null;
                                aVar.f10542y = null;
                                Log.w("a", "Preview frame is too small");
                            }
                        }
                        aVar.requestLayout();
                        aVar.g();
                    } else {
                        aVar.f10543z = null;
                        aVar.f10542y = null;
                        aVar.f10540w = null;
                        throw new IllegalStateException("containerSize or previewSize is not set yet");
                    }
                }
                return true;
            }
            if (i10 == R.id.zxing_camera_error) {
                Exception exc = (Exception) message.obj;
                if (aVar.f10527a == null) {
                    z10 = false;
                }
                if (z10) {
                    aVar.c();
                    aVar.G.b(exc);
                }
            } else if (i10 == R.id.zxing_camera_closed) {
                aVar.G.d();
            }
            return false;
        }
    }

    /* compiled from: CameraPreview.java */
    /* loaded from: classes2.dex */
    public class c implements o {
        public c() {
        }
    }

    /* compiled from: CameraPreview.java */
    /* loaded from: classes2.dex */
    public class d implements e {
        public d() {
        }

        @Override // com.journeyapps.barcodescanner.a.e
        public final void a() {
            Iterator it = a.this.f10536r.iterator();
            while (it.hasNext()) {
                ((e) it.next()).a();
            }
        }

        @Override // com.journeyapps.barcodescanner.a.e
        public final void b(Exception exc) {
            Iterator it = a.this.f10536r.iterator();
            while (it.hasNext()) {
                ((e) it.next()).b(exc);
            }
        }

        @Override // com.journeyapps.barcodescanner.a.e
        public final void c() {
            Iterator it = a.this.f10536r.iterator();
            while (it.hasNext()) {
                ((e) it.next()).c();
            }
        }

        @Override // com.journeyapps.barcodescanner.a.e
        public final void d() {
            Iterator it = a.this.f10536r.iterator();
            while (it.hasNext()) {
                ((e) it.next()).d();
            }
        }

        @Override // com.journeyapps.barcodescanner.a.e
        public final void e() {
            Iterator it = a.this.f10536r.iterator();
            while (it.hasNext()) {
                ((e) it.next()).e();
            }
        }
    }

    /* compiled from: CameraPreview.java */
    /* loaded from: classes2.dex */
    public interface e {
        void a();

        void b(Exception exc);

        void c();

        void d();

        void e();
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10530d = false;
        this.f10533i = false;
        this.f10535q = -1;
        this.f10536r = new ArrayList();
        this.f10538t = new vi.e();
        this.f10542y = null;
        this.f10543z = null;
        this.A = null;
        this.B = 0.1d;
        this.C = null;
        this.D = false;
        this.E = new SurfaceHolderCallbackC0132a();
        b bVar = new b();
        this.F = new c();
        this.G = new d();
        if (getBackground() == null) {
            setBackgroundColor(-16777216);
        }
        b(attributeSet);
        this.f10528b = (WindowManager) context.getSystemService("window");
        this.f10529c = new Handler(bVar);
        this.f10534p = new q();
    }

    public static void a(a aVar) {
        boolean z10;
        if (aVar.f10527a != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && aVar.getDisplayRotation() != aVar.f10535q) {
            aVar.c();
            aVar.e();
        }
    }

    private int getDisplayRotation() {
        return this.f10528b.getDefaultDisplay().getRotation();
    }

    public final void b(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, g.H);
        int dimension = (int) obtainStyledAttributes.getDimension(1, -1.0f);
        int dimension2 = (int) obtainStyledAttributes.getDimension(0, -1.0f);
        if (dimension > 0 && dimension2 > 0) {
            this.A = new r(dimension, dimension2);
        }
        this.f10530d = obtainStyledAttributes.getBoolean(3, true);
        int integer = obtainStyledAttributes.getInteger(2, -1);
        if (integer == 1) {
            this.C = new vi.g();
        } else if (integer == 2) {
            this.C = new i();
        } else if (integer == 3) {
            this.C = new j();
        }
        obtainStyledAttributes.recycle();
    }

    public void c() {
        TextureView textureView;
        SurfaceView surfaceView;
        ac.g.F();
        Log.d("a", "pause()");
        this.f10535q = -1;
        vi.c cVar = this.f10527a;
        if (cVar != null) {
            ac.g.F();
            if (cVar.f33457f) {
                cVar.f33452a.b(cVar.f33463m);
            } else {
                cVar.f33458g = true;
            }
            cVar.f33457f = false;
            this.f10527a = null;
            this.f10533i = false;
        } else {
            this.f10529c.sendEmptyMessage(R.id.zxing_camera_closed);
        }
        if (this.f10541x == null && (surfaceView = this.f10531e) != null) {
            surfaceView.getHolder().removeCallback(this.E);
        }
        if (this.f10541x == null && (textureView = this.f10532f) != null) {
            textureView.setSurfaceTextureListener(null);
        }
        this.u = null;
        this.f10539v = null;
        this.f10543z = null;
        q qVar = this.f10534p;
        p pVar = qVar.f32630c;
        if (pVar != null) {
            pVar.disable();
        }
        qVar.f32630c = null;
        qVar.f32629b = null;
        qVar.f32631d = null;
        this.G.c();
    }

    public final void e() {
        ac.g.F();
        Log.d("a", "resume()");
        if (this.f10527a != null) {
            Log.w("a", "initCamera called twice");
        } else {
            vi.c cVar = new vi.c(getContext());
            vi.e eVar = this.f10538t;
            if (!cVar.f33457f) {
                cVar.f33459i = eVar;
                cVar.f33454c.f33475g = eVar;
            }
            this.f10527a = cVar;
            cVar.f33455d = this.f10529c;
            ac.g.F();
            cVar.f33457f = true;
            cVar.f33458g = false;
            f fVar = cVar.f33452a;
            c.a aVar = cVar.f33460j;
            synchronized (fVar.f33490d) {
                fVar.f33489c++;
                fVar.b(aVar);
            }
            this.f10535q = getDisplayRotation();
        }
        if (this.f10541x != null) {
            g();
        } else {
            SurfaceView surfaceView = this.f10531e;
            if (surfaceView != null) {
                surfaceView.getHolder().addCallback(this.E);
            } else {
                TextureView textureView = this.f10532f;
                if (textureView != null) {
                    if (textureView.isAvailable()) {
                        this.f10532f.getSurfaceTexture();
                        this.f10541x = new r(this.f10532f.getWidth(), this.f10532f.getHeight());
                        g();
                    } else {
                        this.f10532f.setSurfaceTextureListener(new ui.d(this));
                    }
                }
            }
        }
        requestLayout();
        q qVar = this.f10534p;
        Context context = getContext();
        c cVar2 = this.F;
        p pVar = qVar.f32630c;
        if (pVar != null) {
            pVar.disable();
        }
        qVar.f32630c = null;
        qVar.f32629b = null;
        qVar.f32631d = null;
        Context applicationContext = context.getApplicationContext();
        qVar.f32631d = cVar2;
        qVar.f32629b = (WindowManager) applicationContext.getSystemService("window");
        p pVar2 = new p(qVar, applicationContext);
        qVar.f32630c = pVar2;
        pVar2.enable();
        qVar.f32628a = qVar.f32629b.getDefaultDisplay().getRotation();
    }

    public final void f(a0 a0Var) {
        if (!this.f10533i && this.f10527a != null) {
            Log.i("a", "Starting preview");
            vi.c cVar = this.f10527a;
            cVar.f33453b = a0Var;
            ac.g.F();
            if (cVar.f33457f) {
                cVar.f33452a.b(cVar.f33462l);
                this.f10533i = true;
                d();
                this.G.e();
                return;
            }
            throw new IllegalStateException("CameraInstance is not open");
        }
    }

    public final void g() {
        Rect rect;
        float f10;
        r rVar = this.f10541x;
        if (rVar != null && this.f10539v != null && (rect = this.f10540w) != null) {
            if (this.f10531e != null && rVar.equals(new r(rect.width(), this.f10540w.height()))) {
                f(new a0(this.f10531e.getHolder()));
                return;
            }
            TextureView textureView = this.f10532f;
            if (textureView != null && textureView.getSurfaceTexture() != null) {
                if (this.f10539v != null) {
                    int width = this.f10532f.getWidth();
                    int height = this.f10532f.getHeight();
                    r rVar2 = this.f10539v;
                    float f11 = height;
                    float f12 = width / f11;
                    float f13 = rVar2.f32632a / rVar2.f32633b;
                    float f14 = 1.0f;
                    if (f12 < f13) {
                        float f15 = f13 / f12;
                        f10 = 1.0f;
                        f14 = f15;
                    } else {
                        f10 = f12 / f13;
                    }
                    Matrix matrix = new Matrix();
                    matrix.setScale(f14, f10);
                    float f16 = width;
                    matrix.postTranslate((f16 - (f14 * f16)) / 2.0f, (f11 - (f10 * f11)) / 2.0f);
                    this.f10532f.setTransform(matrix);
                }
                f(new a0(this.f10532f.getSurfaceTexture()));
            }
        }
    }

    public vi.c getCameraInstance() {
        return this.f10527a;
    }

    public vi.e getCameraSettings() {
        return this.f10538t;
    }

    public Rect getFramingRect() {
        return this.f10542y;
    }

    public r getFramingRectSize() {
        return this.A;
    }

    public double getMarginFraction() {
        return this.B;
    }

    public Rect getPreviewFramingRect() {
        return this.f10543z;
    }

    public m getPreviewScalingStrategy() {
        m mVar = this.C;
        if (mVar != null) {
            return mVar;
        }
        if (this.f10532f != null) {
            return new vi.g();
        }
        return new i();
    }

    public r getPreviewSize() {
        return this.f10539v;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f10530d) {
            TextureView textureView = new TextureView(getContext());
            this.f10532f = textureView;
            textureView.setSurfaceTextureListener(new ui.d(this));
            addView(this.f10532f);
            return;
        }
        SurfaceView surfaceView = new SurfaceView(getContext());
        this.f10531e = surfaceView;
        surfaceView.getHolder().addCallback(this.E);
        addView(this.f10531e);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        r rVar = new r(i12 - i10, i13 - i11);
        this.u = rVar;
        vi.c cVar = this.f10527a;
        if (cVar != null && cVar.f33456e == null) {
            h hVar = new h(getDisplayRotation(), rVar);
            this.f10537s = hVar;
            hVar.f33493c = getPreviewScalingStrategy();
            vi.c cVar2 = this.f10527a;
            h hVar2 = this.f10537s;
            cVar2.f33456e = hVar2;
            cVar2.f33454c.h = hVar2;
            ac.g.F();
            if (cVar2.f33457f) {
                cVar2.f33452a.b(cVar2.f33461k);
                boolean z11 = this.D;
                if (z11) {
                    vi.c cVar3 = this.f10527a;
                    cVar3.getClass();
                    ac.g.F();
                    if (cVar3.f33457f) {
                        cVar3.f33452a.b(new xh.a(1, cVar3, z11));
                    }
                }
            } else {
                throw new IllegalStateException("CameraInstance is not open");
            }
        }
        SurfaceView surfaceView = this.f10531e;
        if (surfaceView != null) {
            Rect rect = this.f10540w;
            if (rect == null) {
                surfaceView.layout(0, 0, getWidth(), getHeight());
                return;
            } else {
                surfaceView.layout(rect.left, rect.top, rect.right, rect.bottom);
                return;
            }
        }
        TextureView textureView = this.f10532f;
        if (textureView != null) {
            textureView.layout(0, 0, getWidth(), getHeight());
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("super"));
        setTorch(bundle.getBoolean("torch"));
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", onSaveInstanceState);
        bundle.putBoolean("torch", this.D);
        return bundle;
    }

    public void setCameraSettings(vi.e eVar) {
        this.f10538t = eVar;
    }

    public void setFramingRectSize(r rVar) {
        this.A = rVar;
    }

    public void setMarginFraction(double d5) {
        if (d5 < 0.5d) {
            this.B = d5;
            return;
        }
        throw new IllegalArgumentException("The margin fraction must be less than 0.5");
    }

    public void setPreviewScalingStrategy(m mVar) {
        this.C = mVar;
    }

    public void setTorch(boolean z10) {
        this.D = z10;
        vi.c cVar = this.f10527a;
        if (cVar != null) {
            ac.g.F();
            if (cVar.f33457f) {
                cVar.f33452a.b(new xh.a(1, cVar, z10));
            }
        }
    }

    public void setUseTextureView(boolean z10) {
        this.f10530d = z10;
    }

    public void d() {
    }

    /* compiled from: CameraPreview.java */
    /* renamed from: com.journeyapps.barcodescanner.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class SurfaceHolderCallbackC0132a implements SurfaceHolder.Callback {
        public SurfaceHolderCallbackC0132a() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            if (surfaceHolder == null) {
                int i13 = a.H;
                Log.e("a", "*** WARNING *** surfaceChanged() gave us a null surface!");
            } else {
                r rVar = new r(i11, i12);
                a aVar = a.this;
                aVar.f10541x = rVar;
                aVar.g();
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            a.this.f10541x = null;
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        }
    }
}
