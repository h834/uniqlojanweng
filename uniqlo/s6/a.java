package s6;

import androidx.annotation.NonNull;
import java.io.InputStream;
import java.util.ArrayDeque;
import l6.j;
import r6.g;
import r6.m;
import r6.n;
import r6.o;
import r6.p;
import r6.s;

/* compiled from: HttpGlideUrlLoader.java */
/* loaded from: classes.dex */
public final class a implements o<g, InputStream> {

    /* renamed from: b, reason: collision with root package name */
    public static final k6.f<Integer> f30470b = k6.f.a(2500, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");

    /* renamed from: a, reason: collision with root package name */
    public final n<g, g> f30471a;

    /* compiled from: HttpGlideUrlLoader.java */
    /* renamed from: s6.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0426a implements p<g, InputStream> {

        /* renamed from: a, reason: collision with root package name */
        public final n<g, g> f30472a = new n<>();

        @Override // r6.p
        @NonNull
        public final o<g, InputStream> b(s sVar) {
            return new a(this.f30472a);
        }
    }

    public a(n<g, g> nVar) {
        this.f30471a = nVar;
    }

    @Override // r6.o
    public final o.a<InputStream> a(@NonNull g gVar, int i10, int i11, @NonNull k6.g gVar2) {
        Object obj;
        g gVar3 = gVar;
        n<g, g> nVar = this.f30471a;
        if (nVar != null) {
            n.a a10 = n.a.a(gVar3);
            m mVar = nVar.f29074a;
            synchronized (mVar) {
                obj = mVar.f15609a.get(a10);
            }
            ArrayDeque arrayDeque = n.a.f29075d;
            synchronized (arrayDeque) {
                arrayDeque.offer(a10);
            }
            g gVar4 = (g) obj;
            if (gVar4 == null) {
                mVar.c(n.a.a(gVar3), gVar3);
            } else {
                gVar3 = gVar4;
            }
        }
        return new o.a<>(gVar3, new j(gVar3, ((Integer) gVar2.c(f30470b)).intValue()));
    }

    @Override // r6.o
    public final /* bridge */ /* synthetic */ boolean b(@NonNull g gVar) {
        return true;
    }
}
