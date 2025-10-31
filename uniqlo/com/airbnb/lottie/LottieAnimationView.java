package com.airbnb.lottie;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.PathMeasure;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import com.uniqlo.sg.catalogue.R;
import g6.g;
import java.io.ByteArrayInputStream;
import java.io.InterruptedIOException;
import java.lang.ref.WeakReference;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import javax.net.ssl.SSLException;
import mp.t;
import u5.f;
import u5.h;
import u5.i;
import u5.l;
import u5.m;
import u5.n;
import u5.q;
import u5.r;
import u5.s;
import u5.u;
import v0.e0;
import v0.p0;

/* loaded from: classes.dex */
public class LottieAnimationView extends AppCompatImageView {
    public static final a D = new a();
    public int A;
    public q<u5.c> B;
    public u5.c C;

    /* renamed from: d, reason: collision with root package name */
    public final b f7656d;

    /* renamed from: e, reason: collision with root package name */
    public final c f7657e;

    /* renamed from: f, reason: collision with root package name */
    public l<Throwable> f7658f;

    /* renamed from: i, reason: collision with root package name */
    public int f7659i;

    /* renamed from: p, reason: collision with root package name */
    public final i f7660p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f7661q;

    /* renamed from: r, reason: collision with root package name */
    public String f7662r;

    /* renamed from: s, reason: collision with root package name */
    public int f7663s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7664t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f7665v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f7666w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f7667x;

    /* renamed from: y, reason: collision with root package name */
    public s f7668y;

    /* renamed from: z, reason: collision with root package name */
    public final HashSet f7669z;

    /* loaded from: classes.dex */
    public class a implements l<Throwable> {
        @Override // u5.l
        public final void onResult(Throwable th2) {
            boolean z10;
            Throwable th3 = th2;
            PathMeasure pathMeasure = g.f14642a;
            if (!(th3 instanceof SocketException) && !(th3 instanceof ClosedChannelException) && !(th3 instanceof InterruptedIOException) && !(th3 instanceof ProtocolException) && !(th3 instanceof SSLException) && !(th3 instanceof UnknownHostException) && !(th3 instanceof UnknownServiceException)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                g6.c.f14630a.getClass();
                HashSet hashSet = g6.b.f14629a;
                if (!hashSet.contains("Unable to load composition.")) {
                    Log.w("LOTTIE", "Unable to load composition.", th3);
                    hashSet.add("Unable to load composition.");
                    return;
                }
                return;
            }
            throw new IllegalStateException("Unable to parse composition", th3);
        }
    }

    /* loaded from: classes.dex */
    public class b implements l<u5.c> {
        public b() {
        }

        @Override // u5.l
        public final void onResult(u5.c cVar) {
            LottieAnimationView.this.setComposition(cVar);
        }
    }

    /* loaded from: classes.dex */
    public class c implements l<Throwable> {
        public c() {
        }

        @Override // u5.l
        public final void onResult(Throwable th2) {
            Throwable th3 = th2;
            LottieAnimationView lottieAnimationView = LottieAnimationView.this;
            int i10 = lottieAnimationView.f7659i;
            if (i10 != 0) {
                lottieAnimationView.setImageResource(i10);
            }
            l lVar = lottieAnimationView.f7658f;
            if (lVar == null) {
                lVar = LottieAnimationView.D;
            }
            lVar.onResult(th3);
        }
    }

    /* loaded from: classes.dex */
    public static /* synthetic */ class d {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7672a;

        static {
            int[] iArr = new int[s.values().length];
            f7672a = iArr;
            try {
                iArr[s.HARDWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7672a[s.SOFTWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7672a[s.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes.dex */
    public static class e extends View.BaseSavedState {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        public String f7673a;

        /* renamed from: b, reason: collision with root package name */
        public int f7674b;

        /* renamed from: c, reason: collision with root package name */
        public float f7675c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f7676d;

        /* renamed from: e, reason: collision with root package name */
        public String f7677e;

        /* renamed from: f, reason: collision with root package name */
        public int f7678f;

        /* renamed from: i, reason: collision with root package name */
        public int f7679i;

        /* loaded from: classes.dex */
        public class a implements Parcelable.Creator<e> {
            @Override // android.os.Parcelable.Creator
            public final e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final e[] newArray(int i10) {
                return new e[i10];
            }
        }

        public e(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f7673a);
            parcel.writeFloat(this.f7675c);
            parcel.writeInt(this.f7676d ? 1 : 0);
            parcel.writeString(this.f7677e);
            parcel.writeInt(this.f7678f);
            parcel.writeInt(this.f7679i);
        }

        public e(Parcel parcel) {
            super(parcel);
            this.f7673a = parcel.readString();
            this.f7675c = parcel.readFloat();
            this.f7676d = parcel.readInt() == 1;
            this.f7677e = parcel.readString();
            this.f7678f = parcel.readInt();
            this.f7679i = parcel.readInt();
        }
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7656d = new b();
        this.f7657e = new c();
        this.f7659i = 0;
        this.f7660p = new i();
        this.f7664t = false;
        this.u = false;
        this.f7665v = false;
        this.f7666w = false;
        this.f7667x = true;
        this.f7668y = s.AUTOMATIC;
        this.f7669z = new HashSet();
        this.A = 0;
        e(attributeSet, R.attr.lottieAnimationViewStyle);
    }

    private void setCompositionTask(q<u5.c> qVar) {
        this.C = null;
        this.f7660p.c();
        c();
        b bVar = this.f7656d;
        synchronized (qVar) {
            if (qVar.f32159d != null && qVar.f32159d.f32152a != null) {
                bVar.onResult(qVar.f32159d.f32152a);
            }
            qVar.f32156a.add(bVar);
        }
        c cVar = this.f7657e;
        synchronized (qVar) {
            if (qVar.f32159d != null && qVar.f32159d.f32153b != null) {
                cVar.onResult(qVar.f32159d.f32153b);
            }
            qVar.f32157b.add(cVar);
        }
        this.B = qVar;
    }

    @Override // android.view.View
    public final void buildDrawingCache(boolean z10) {
        this.A++;
        super.buildDrawingCache(z10);
        if (this.A == 1 && getWidth() > 0 && getHeight() > 0 && getLayerType() == 1 && getDrawingCache(z10) == null) {
            setRenderMode(s.HARDWARE);
        }
        this.A--;
        t.p();
    }

    public final void c() {
        q<u5.c> qVar = this.B;
        if (qVar != null) {
            b bVar = this.f7656d;
            synchronized (qVar) {
                qVar.f32156a.remove(bVar);
            }
            q<u5.c> qVar2 = this.B;
            c cVar = this.f7657e;
            synchronized (qVar2) {
                qVar2.f32157b.remove(cVar);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (r0 != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        boolean z10;
        int i10 = d.f7672a[this.f7668y.ordinal()];
        int i11 = 2;
        if (i10 != 1) {
            if (i10 != 2 && i10 == 3) {
                u5.c cVar = this.C;
                if (cVar != null) {
                    boolean z11 = cVar.f32062n;
                }
                if (cVar != null && cVar.f32063o > 4) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            }
            i11 = 1;
        }
        if (i11 != getLayerType()) {
            setLayerType(i11, null);
        }
    }

    public final void e(AttributeSet attributeSet, int i10) {
        String string;
        boolean z10 = false;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, a7.g.C, i10, 0);
        if (!isInEditMode()) {
            this.f7667x = obtainStyledAttributes.getBoolean(1, true);
            boolean hasValue = obtainStyledAttributes.hasValue(9);
            boolean hasValue2 = obtainStyledAttributes.hasValue(5);
            boolean hasValue3 = obtainStyledAttributes.hasValue(15);
            if (hasValue && hasValue2) {
                throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
            }
            if (hasValue) {
                int resourceId = obtainStyledAttributes.getResourceId(9, 0);
                if (resourceId != 0) {
                    setAnimation(resourceId);
                }
            } else if (hasValue2) {
                String string2 = obtainStyledAttributes.getString(5);
                if (string2 != null) {
                    setAnimation(string2);
                }
            } else if (hasValue3 && (string = obtainStyledAttributes.getString(15)) != null) {
                setAnimationFromUrl(string);
            }
            setFallbackResource(obtainStyledAttributes.getResourceId(4, 0));
        }
        if (obtainStyledAttributes.getBoolean(0, false)) {
            this.f7665v = true;
            this.f7666w = true;
        }
        boolean z11 = obtainStyledAttributes.getBoolean(7, false);
        i iVar = this.f7660p;
        if (z11) {
            iVar.f32081c.setRepeatCount(-1);
        }
        if (obtainStyledAttributes.hasValue(12)) {
            setRepeatMode(obtainStyledAttributes.getInt(12, 1));
        }
        if (obtainStyledAttributes.hasValue(11)) {
            setRepeatCount(obtainStyledAttributes.getInt(11, -1));
        }
        if (obtainStyledAttributes.hasValue(14)) {
            setSpeed(obtainStyledAttributes.getFloat(14, 1.0f));
        }
        setImageAssetsFolder(obtainStyledAttributes.getString(6));
        setProgress(obtainStyledAttributes.getFloat(8, 0.0f));
        boolean z12 = obtainStyledAttributes.getBoolean(3, false);
        if (iVar.f32090t != z12) {
            iVar.f32090t = z12;
            if (iVar.f32080b != null) {
                iVar.b();
            }
        }
        if (obtainStyledAttributes.hasValue(2)) {
            iVar.a(new z5.e("**"), n.C, new h6.c(new u5.t(obtainStyledAttributes.getColor(2, 0))));
        }
        if (obtainStyledAttributes.hasValue(13)) {
            iVar.f32082d = obtainStyledAttributes.getFloat(13, 1.0f);
            iVar.p();
        }
        if (obtainStyledAttributes.hasValue(10)) {
            s sVar = s.AUTOMATIC;
            int i11 = obtainStyledAttributes.getInt(10, sVar.ordinal());
            if (i11 >= s.values().length) {
                i11 = sVar.ordinal();
            }
            setRenderMode(s.values()[i11]);
        }
        if (getScaleType() != null) {
            iVar.f32086p = getScaleType();
        }
        obtainStyledAttributes.recycle();
        Context context = getContext();
        PathMeasure pathMeasure = g.f14642a;
        if (Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f) {
            z10 = true;
        }
        iVar.f32083e = Boolean.valueOf(z10).booleanValue();
        d();
        this.f7661q = true;
    }

    public final void f() {
        this.f7666w = false;
        this.f7665v = false;
        this.u = false;
        this.f7664t = false;
        i iVar = this.f7660p;
        iVar.f32085i.clear();
        iVar.f32081c.f(true);
        d();
    }

    public final void g() {
        if (isShown()) {
            this.f7660p.e();
            d();
        } else {
            this.f7664t = true;
        }
    }

    public u5.c getComposition() {
        return this.C;
    }

    public long getDuration() {
        if (this.C != null) {
            return r0.b();
        }
        return 0L;
    }

    public int getFrame() {
        return (int) this.f7660p.f32081c.f14634f;
    }

    public String getImageAssetsFolder() {
        return this.f7660p.f32088r;
    }

    public float getMaxFrame() {
        return this.f7660p.f32081c.c();
    }

    public float getMinFrame() {
        return this.f7660p.f32081c.d();
    }

    public r getPerformanceTracker() {
        u5.c cVar = this.f7660p.f32080b;
        if (cVar != null) {
            return cVar.f32050a;
        }
        return null;
    }

    public float getProgress() {
        g6.d dVar = this.f7660p.f32081c;
        u5.c cVar = dVar.f14638r;
        if (cVar == null) {
            return 0.0f;
        }
        float f10 = dVar.f14634f;
        float f11 = cVar.f32059k;
        return (f10 - f11) / (cVar.f32060l - f11);
    }

    public int getRepeatCount() {
        return this.f7660p.f32081c.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.f7660p.f32081c.getRepeatMode();
    }

    public float getScale() {
        return this.f7660p.f32082d;
    }

    public float getSpeed() {
        return this.f7660p.f32081c.f14631c;
    }

    public final void h() {
        if (isShown()) {
            this.f7660p.f();
            d();
        } else {
            this.f7664t = false;
            this.u = true;
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable drawable2 = getDrawable();
        i iVar = this.f7660p;
        if (drawable2 == iVar) {
            super.invalidateDrawable(iVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f7666w || this.f7665v) {
            g();
            this.f7666w = false;
            this.f7665v = false;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        boolean z10;
        i iVar = this.f7660p;
        g6.d dVar = iVar.f32081c;
        if (dVar == null) {
            z10 = false;
        } else {
            z10 = dVar.f14639s;
        }
        if (z10) {
            this.f7665v = false;
            this.u = false;
            this.f7664t = false;
            iVar.f32085i.clear();
            iVar.f32081c.cancel();
            d();
            this.f7665v = true;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof e)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        e eVar = (e) parcelable;
        super.onRestoreInstanceState(eVar.getSuperState());
        String str = eVar.f7673a;
        this.f7662r = str;
        if (!TextUtils.isEmpty(str)) {
            setAnimation(this.f7662r);
        }
        int i10 = eVar.f7674b;
        this.f7663s = i10;
        if (i10 != 0) {
            setAnimation(i10);
        }
        setProgress(eVar.f7675c);
        if (eVar.f7676d) {
            g();
        }
        this.f7660p.f32088r = eVar.f7677e;
        setRepeatMode(eVar.f7678f);
        setRepeatCount(eVar.f7679i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
    
        if (r6.f7665v != false) goto L15;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Parcelable onSaveInstanceState() {
        float f10;
        boolean z10;
        e eVar = new e(super.onSaveInstanceState());
        eVar.f7673a = this.f7662r;
        eVar.f7674b = this.f7663s;
        i iVar = this.f7660p;
        g6.d dVar = iVar.f32081c;
        u5.c cVar = dVar.f14638r;
        if (cVar == null) {
            f10 = 0.0f;
        } else {
            float f11 = dVar.f14634f;
            float f12 = cVar.f32059k;
            f10 = (f11 - f12) / (cVar.f32060l - f12);
        }
        eVar.f7675c = f10;
        boolean z11 = false;
        if (dVar == null) {
            z10 = false;
        } else {
            z10 = dVar.f14639s;
        }
        if (!z10) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            if (!e0.g.b(this)) {
            }
            eVar.f7676d = z11;
            eVar.f7677e = iVar.f32088r;
            g6.d dVar2 = iVar.f32081c;
            eVar.f7678f = dVar2.getRepeatMode();
            eVar.f7679i = dVar2.getRepeatCount();
            return eVar;
        }
        z11 = true;
        eVar.f7676d = z11;
        eVar.f7677e = iVar.f32088r;
        g6.d dVar22 = iVar.f32081c;
        eVar.f7678f = dVar22.getRepeatMode();
        eVar.f7679i = dVar22.getRepeatCount();
        return eVar;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(@NonNull View view, int i10) {
        if (!this.f7661q) {
            return;
        }
        boolean z10 = false;
        if (isShown()) {
            if (this.u) {
                h();
            } else if (this.f7664t) {
                g();
            }
            this.u = false;
            this.f7664t = false;
            return;
        }
        g6.d dVar = this.f7660p.f32081c;
        if (dVar != null) {
            z10 = dVar.f14639s;
        }
        if (z10) {
            f();
            this.u = true;
        }
    }

    public void setAnimation(int i10) {
        q<u5.c> a10;
        this.f7663s = i10;
        this.f7662r = null;
        if (this.f7667x) {
            Context context = getContext();
            a10 = u5.d.a(u5.d.f(context, i10), new u5.g(new WeakReference(context), context.getApplicationContext(), i10));
        } else {
            Context context2 = getContext();
            HashMap hashMap = u5.d.f32064a;
            a10 = u5.d.a(null, new u5.g(new WeakReference(context2), context2.getApplicationContext(), i10));
        }
        setCompositionTask(a10);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        setCompositionTask(u5.d.a(null, new h(new ByteArrayInputStream(str.getBytes()))));
    }

    public void setAnimationFromUrl(String str) {
        q<u5.c> a10;
        if (this.f7667x) {
            Context context = getContext();
            HashMap hashMap = u5.d.f32064a;
            String k10 = a0.a.k("url_", str);
            a10 = u5.d.a(k10, new u5.e(context, str, k10));
        } else {
            a10 = u5.d.a(null, new u5.e(getContext(), str, null));
        }
        setCompositionTask(a10);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z10) {
        this.f7660p.f32093x = z10;
    }

    public void setCacheComposition(boolean z10) {
        this.f7667x = z10;
    }

    public void setComposition(@NonNull u5.c cVar) {
        i iVar = this.f7660p;
        iVar.setCallback(this);
        this.C = cVar;
        boolean z10 = false;
        if (iVar.f32080b != cVar) {
            iVar.f32095z = false;
            iVar.c();
            iVar.f32080b = cVar;
            iVar.b();
            g6.d dVar = iVar.f32081c;
            if (dVar.f14638r == null) {
                z10 = true;
            }
            dVar.f14638r = cVar;
            if (z10) {
                dVar.i((int) Math.max(dVar.f14636p, cVar.f32059k), (int) Math.min(dVar.f14637q, cVar.f32060l));
            } else {
                dVar.i((int) cVar.f32059k, (int) cVar.f32060l);
            }
            float f10 = dVar.f14634f;
            dVar.f14634f = 0.0f;
            dVar.g((int) f10);
            dVar.b();
            iVar.o(dVar.getAnimatedFraction());
            iVar.f32082d = iVar.f32082d;
            iVar.p();
            iVar.p();
            ArrayList<i.n> arrayList = iVar.f32085i;
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                ((i.n) it.next()).run();
                it.remove();
            }
            arrayList.clear();
            cVar.f32050a.f32161a = iVar.f32092w;
            Drawable.Callback callback = iVar.getCallback();
            if (callback instanceof ImageView) {
                ImageView imageView = (ImageView) callback;
                imageView.setImageDrawable(null);
                imageView.setImageDrawable(iVar);
            }
            z10 = true;
        }
        d();
        if (getDrawable() == iVar && !z10) {
            return;
        }
        onVisibilityChanged(this, getVisibility());
        requestLayout();
        Iterator it2 = this.f7669z.iterator();
        while (it2.hasNext()) {
            ((m) it2.next()).a();
        }
    }

    public void setFailureListener(l<Throwable> lVar) {
        this.f7658f = lVar;
    }

    public void setFallbackResource(int i10) {
        this.f7659i = i10;
    }

    public void setFontAssetDelegate(u5.a aVar) {
        y5.a aVar2 = this.f7660p.f32089s;
    }

    public void setFrame(int i10) {
        this.f7660p.g(i10);
    }

    public void setImageAssetDelegate(u5.b bVar) {
        y5.b bVar2 = this.f7660p.f32087q;
    }

    public void setImageAssetsFolder(String str) {
        this.f7660p.f32088r = str;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        c();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        c();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        c();
        super.setImageResource(i10);
    }

    public void setMaxFrame(int i10) {
        this.f7660p.h(i10);
    }

    public void setMaxProgress(float f10) {
        this.f7660p.j(f10);
    }

    public void setMinAndMaxFrame(String str) {
        this.f7660p.k(str);
    }

    public void setMinFrame(int i10) {
        this.f7660p.l(i10);
    }

    public void setMinProgress(float f10) {
        this.f7660p.n(f10);
    }

    public void setPerformanceTrackingEnabled(boolean z10) {
        i iVar = this.f7660p;
        iVar.f32092w = z10;
        u5.c cVar = iVar.f32080b;
        if (cVar != null) {
            cVar.f32050a.f32161a = z10;
        }
    }

    public void setProgress(float f10) {
        this.f7660p.o(f10);
    }

    public void setRenderMode(s sVar) {
        this.f7668y = sVar;
        d();
    }

    public void setRepeatCount(int i10) {
        this.f7660p.f32081c.setRepeatCount(i10);
    }

    public void setRepeatMode(int i10) {
        this.f7660p.f32081c.setRepeatMode(i10);
    }

    public void setSafeMode(boolean z10) {
        this.f7660p.f32084f = z10;
    }

    public void setScale(float f10) {
        i iVar = this.f7660p;
        iVar.f32082d = f10;
        iVar.p();
        if (getDrawable() == iVar) {
            setImageDrawable(null);
            setImageDrawable(iVar);
        }
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        super.setScaleType(scaleType);
        i iVar = this.f7660p;
        if (iVar != null) {
            iVar.f32086p = scaleType;
        }
    }

    public void setSpeed(float f10) {
        this.f7660p.f32081c.f14631c = f10;
    }

    public void setTextDelegate(u uVar) {
        this.f7660p.getClass();
    }

    public void setMaxFrame(String str) {
        this.f7660p.i(str);
    }

    public void setMinFrame(String str) {
        this.f7660p.m(str);
    }

    public void setAnimation(String str) {
        q<u5.c> a10;
        this.f7662r = str;
        this.f7663s = 0;
        if (this.f7667x) {
            Context context = getContext();
            HashMap hashMap = u5.d.f32064a;
            String k10 = a0.a.k("asset_", str);
            a10 = u5.d.a(k10, new f(context.getApplicationContext(), str, k10));
        } else {
            Context context2 = getContext();
            HashMap hashMap2 = u5.d.f32064a;
            a10 = u5.d.a(null, new f(context2.getApplicationContext(), str, null));
        }
        setCompositionTask(a10);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f7656d = new b();
        this.f7657e = new c();
        this.f7659i = 0;
        this.f7660p = new i();
        this.f7664t = false;
        this.u = false;
        this.f7665v = false;
        this.f7666w = false;
        this.f7667x = true;
        this.f7668y = s.AUTOMATIC;
        this.f7669z = new HashSet();
        this.A = 0;
        e(attributeSet, i10);
    }
}
