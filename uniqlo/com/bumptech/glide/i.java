package com.bumptech.glide;

import a7.n;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.Log;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import h7.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import n6.l;

/* compiled from: RequestBuilder.java */
/* loaded from: classes.dex */
public class i<TranscodeType> extends d7.a<i<TranscodeType>> {
    public final Context I;
    public final j J;
    public final Class<TranscodeType> K;
    public final f L;

    @NonNull
    public k<?, ? super TranscodeType> M;
    public Object N;
    public ArrayList O;
    public boolean P;

    /* compiled from: RequestBuilder.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7897a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f7898b;

        static {
            int[] iArr = new int[h.values().length];
            f7898b = iArr;
            try {
                iArr[h.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7898b[h.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7898b[h.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7898b[h.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f7897a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7897a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7897a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7897a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7897a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7897a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f7897a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f7897a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    static {
        new d7.e().f(l.f24183c).v(h.LOW).z(true);
    }

    public i(@NonNull c cVar, j jVar, Class<TranscodeType> cls, Context context) {
        d7.e eVar;
        this.J = jVar;
        this.K = cls;
        this.I = context;
        Map<Class<?>, k<?, ?>> map = jVar.f7900a.f7866c.f7893f;
        k kVar = map.get(cls);
        if (kVar == null) {
            for (Map.Entry<Class<?>, k<?, ?>> entry : map.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    kVar = entry.getValue();
                }
            }
        }
        this.M = kVar == null ? f.f7887k : kVar;
        this.L = cVar.f7866c;
        Iterator<d7.d<Object>> it = jVar.f7909r.iterator();
        while (it.hasNext()) {
            G((d7.d) it.next());
        }
        synchronized (jVar) {
            eVar = jVar.f7910s;
        }
        b(eVar);
    }

    @NonNull
    public i<TranscodeType> G(d7.d<TranscodeType> dVar) {
        if (dVar != null) {
            if (this.O == null) {
                this.O = new ArrayList();
            }
            this.O.add(dVar);
        }
        return this;
    }

    @Override // d7.a
    @NonNull
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public i<TranscodeType> b(@NonNull d7.a<?> aVar) {
        h7.j.b(aVar);
        return (i) super.b(aVar);
    }

    @Override // d7.a
    /* renamed from: I, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public i<TranscodeType> d() {
        i<TranscodeType> iVar = (i) super.d();
        iVar.M = (k<?, ? super TranscodeType>) iVar.M.clone();
        return iVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J(@NonNull ImageView imageView) {
        boolean z10;
        d7.a aVar;
        Class<TranscodeType> cls;
        e7.h dVar;
        char[] cArr = h7.k.f15616a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            h7.j.b(imageView);
            if (!d7.a.l(this.f11750a, 2048) && this.f11762v && imageView.getScaleType() != null) {
                switch (a.f7897a[imageView.getScaleType().ordinal()]) {
                    case 1:
                        aVar = d().o();
                        break;
                    case 2:
                        aVar = d().p();
                        break;
                    case 3:
                    case 4:
                    case 5:
                        aVar = d().q();
                        break;
                    case 6:
                        aVar = d().p();
                        break;
                }
                this.L.f7890c.getClass();
                cls = this.K;
                if (!Bitmap.class.equals(cls)) {
                    dVar = new e7.b(imageView);
                } else if (Drawable.class.isAssignableFrom(cls)) {
                    dVar = new e7.d(imageView);
                } else {
                    throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
                }
                L(dVar, aVar, h7.e.f15604a);
                return;
            }
            aVar = this;
            this.L.f7890c.getClass();
            cls = this.K;
            if (!Bitmap.class.equals(cls)) {
            }
            L(dVar, aVar, h7.e.f15604a);
            return;
        }
        throw new IllegalArgumentException("You must call this method on the main thread");
    }

    @NonNull
    public final void K(@NonNull e7.h hVar) {
        L(hVar, this, h7.e.f15604a);
    }

    public final void L(@NonNull e7.h hVar, d7.a aVar, e.a aVar2) {
        boolean z10;
        h7.j.b(hVar);
        if (this.P) {
            Object obj = new Object();
            k<?, ? super TranscodeType> kVar = this.M;
            d7.g O = O(aVar.f11760s, aVar.f11759r, aVar.f11753d, kVar, aVar, hVar, obj, aVar2);
            d7.b i10 = hVar.i();
            if (O.h(i10)) {
                if (!aVar.f11758q && i10.e()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    h7.j.b(i10);
                    if (!i10.isRunning()) {
                        i10.d();
                        return;
                    }
                    return;
                }
            }
            this.J.o(hVar);
            hVar.k(O);
            j jVar = this.J;
            synchronized (jVar) {
                jVar.f7905f.f384a.add(hVar);
                n nVar = jVar.f7903d;
                nVar.f375a.add(O);
                if (!nVar.f377c) {
                    O.d();
                } else {
                    O.clear();
                    if (Log.isLoggable("RequestTracker", 2)) {
                        Log.v("RequestTracker", "Paused, delaying request");
                    }
                    nVar.f376b.add(O);
                }
            }
            return;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    @NonNull
    public i<TranscodeType> M(Object obj) {
        this.N = obj;
        this.P = true;
        return this;
    }

    @NonNull
    public i<TranscodeType> N(String str) {
        this.N = str;
        this.P = true;
        return this;
    }

    public final d7.g O(int i10, int i11, h hVar, k kVar, d7.a aVar, e7.h hVar2, Object obj, e.a aVar2) {
        Context context = this.I;
        Object obj2 = this.N;
        Class<TranscodeType> cls = this.K;
        ArrayList arrayList = this.O;
        f fVar = this.L;
        return new d7.g(context, fVar, obj, obj2, cls, aVar, i10, i11, hVar, hVar2, arrayList, fVar.f7894g, kVar.f7914a, aVar2);
    }
}
