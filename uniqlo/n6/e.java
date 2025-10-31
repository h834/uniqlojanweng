package n6;

import androidx.annotation.NonNull;
import java.io.File;
import java.util.List;
import l6.d;
import n6.h;
import n6.m;
import r6.o;

/* compiled from: DataCacheGenerator.java */
/* loaded from: classes.dex */
public final class e implements h, d.a<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final List<k6.e> f24117a;

    /* renamed from: b, reason: collision with root package name */
    public final i<?> f24118b;

    /* renamed from: c, reason: collision with root package name */
    public final h.a f24119c;

    /* renamed from: d, reason: collision with root package name */
    public int f24120d = -1;

    /* renamed from: e, reason: collision with root package name */
    public k6.e f24121e;

    /* renamed from: f, reason: collision with root package name */
    public List<r6.o<File, ?>> f24122f;

    /* renamed from: i, reason: collision with root package name */
    public int f24123i;

    /* renamed from: p, reason: collision with root package name */
    public volatile o.a<?> f24124p;

    /* renamed from: q, reason: collision with root package name */
    public File f24125q;

    public e(List<k6.e> list, i<?> iVar, h.a aVar) {
        this.f24117a = list;
        this.f24118b = iVar;
        this.f24119c = aVar;
    }

    @Override // n6.h
    public final boolean a() {
        boolean z10;
        boolean z11;
        boolean z12;
        while (true) {
            List<r6.o<File, ?>> list = this.f24122f;
            if (list != null) {
                if (this.f24123i < list.size()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    this.f24124p = null;
                    boolean z13 = false;
                    while (!z13) {
                        if (this.f24123i < this.f24122f.size()) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (!z11) {
                            break;
                        }
                        List<r6.o<File, ?>> list2 = this.f24122f;
                        int i10 = this.f24123i;
                        this.f24123i = i10 + 1;
                        r6.o<File, ?> oVar = list2.get(i10);
                        File file = this.f24125q;
                        i<?> iVar = this.f24118b;
                        this.f24124p = oVar.a(file, iVar.f24135e, iVar.f24136f, iVar.f24138i);
                        if (this.f24124p != null) {
                            if (this.f24118b.c(this.f24124p.f29081c.a()) != null) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                this.f24124p.f29081c.c(this.f24118b.f24144o, this);
                                z13 = true;
                            }
                        }
                    }
                    return z13;
                }
            }
            int i11 = this.f24120d + 1;
            this.f24120d = i11;
            if (i11 >= this.f24117a.size()) {
                return false;
            }
            k6.e eVar = this.f24117a.get(this.f24120d);
            i<?> iVar2 = this.f24118b;
            File b9 = ((m.c) iVar2.h).a().b(new f(eVar, iVar2.f24143n));
            this.f24125q = b9;
            if (b9 != null) {
                this.f24121e = eVar;
                this.f24122f = this.f24118b.f24133c.f7889b.e(b9);
                this.f24123i = 0;
            }
        }
    }

    @Override // n6.h
    public final void cancel() {
        o.a<?> aVar = this.f24124p;
        if (aVar != null) {
            aVar.f29081c.cancel();
        }
    }

    @Override // l6.d.a
    public final void d(@NonNull Exception exc) {
        this.f24119c.d(this.f24121e, exc, this.f24124p.f29081c, k6.a.DATA_DISK_CACHE);
    }

    @Override // l6.d.a
    public final void f(Object obj) {
        this.f24119c.e(this.f24121e, obj, this.f24124p.f29081c, k6.a.DATA_DISK_CACHE, this.f24121e);
    }
}
