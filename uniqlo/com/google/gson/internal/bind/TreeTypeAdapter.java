package com.google.gson.internal.bind;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import jh.h;
import jh.k;
import jh.l;
import jh.m;
import jh.n;
import jh.q;
import jh.w;
import jh.x;

/* loaded from: classes2.dex */
public final class TreeTypeAdapter<T> extends f<T> {

    /* renamed from: a, reason: collision with root package name */
    public final q<T> f10233a;

    /* renamed from: b, reason: collision with root package name */
    public final l<T> f10234b;

    /* renamed from: c, reason: collision with root package name */
    public final h f10235c;

    /* renamed from: d, reason: collision with root package name */
    public final oh.a<T> f10236d;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f10239g;
    public volatile w<T> h;

    /* renamed from: f, reason: collision with root package name */
    public final TreeTypeAdapter<T>.a f10238f = new a();

    /* renamed from: e, reason: collision with root package name */
    public final x f10237e = null;

    /* loaded from: classes2.dex */
    public static final class SingleTypeFactory implements x {
        @Override // jh.x
        public final <T> w<T> b(h hVar, oh.a<T> aVar) {
            aVar.getRawType();
            throw null;
        }
    }

    /* loaded from: classes2.dex */
    public final class a implements k {
    }

    public TreeTypeAdapter(q qVar, l lVar, h hVar, oh.a aVar, boolean z10) {
        this.f10233a = qVar;
        this.f10234b = lVar;
        this.f10235c = hVar;
        this.f10236d = aVar;
        this.f10239g = z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    @Override // jh.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final T a(ph.a aVar) {
        boolean z10;
        m mVar;
        l<T> lVar = this.f10234b;
        if (lVar == null) {
            return d().a(aVar);
        }
        try {
            try {
                aVar.O0();
            } catch (EOFException e10) {
                e = e10;
                z10 = true;
            }
            try {
                mVar = (m) TypeAdapters.f10263z.a(aVar);
            } catch (EOFException e11) {
                e = e11;
                z10 = false;
                if (z10) {
                    mVar = n.f18056a;
                    if (this.f10239g) {
                    }
                    return lVar.deserialize(mVar, this.f10236d.getType(), this.f10238f);
                }
                throw new JsonSyntaxException(e);
            }
            if (this.f10239g) {
                mVar.getClass();
                if (mVar instanceof n) {
                    return null;
                }
            }
            return lVar.deserialize(mVar, this.f10236d.getType(), this.f10238f);
        } catch (MalformedJsonException e12) {
            throw new JsonSyntaxException(e12);
        } catch (IOException e13) {
            throw new JsonIOException(e13);
        } catch (NumberFormatException e14) {
            throw new JsonSyntaxException(e14);
        }
    }

    @Override // jh.w
    public final void b(ph.c cVar, T t7) {
        q<T> qVar = this.f10233a;
        if (qVar == null) {
            d().b(cVar, t7);
            return;
        }
        if (this.f10239g && t7 == null) {
            cVar.m0();
            return;
        }
        this.f10236d.getType();
        TypeAdapters.f10263z.b(cVar, qVar.a());
    }

    @Override // com.google.gson.internal.bind.f
    public final w<T> c() {
        if (this.f10233a != null) {
            return this;
        }
        return d();
    }

    public final w<T> d() {
        w<T> wVar = this.h;
        if (wVar == null) {
            w<T> h = this.f10235c.h(this.f10237e, this.f10236d);
            this.h = h;
            return h;
        }
        return wVar;
    }
}
