package yp;

import com.fastretailing.data.product.entity.local.h;
import io.objectbox.c;
import io.objectbox.f;
import java.io.Serializable;
import vp.g;

/* compiled from: RelationInfo.java */
/* loaded from: classes2.dex */
public final class b<SOURCE, TARGET> implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final c<SOURCE> f37726a;

    /* renamed from: b, reason: collision with root package name */
    public final c<TARGET> f37727b;

    /* renamed from: c, reason: collision with root package name */
    public final f<?> f37728c;

    /* renamed from: d, reason: collision with root package name */
    public final g<TARGET, SOURCE> f37729d;

    public b(c cVar, h hVar, f fVar, g gVar) {
        this.f37726a = cVar;
        this.f37727b = hVar;
        this.f37728c = fVar;
        this.f37729d = null;
    }

    public final String toString() {
        return "RelationInfo from " + this.f37726a.getEntityClass() + " to " + this.f37727b.getEntityClass();
    }

    public b(h hVar, c cVar, vp.f fVar, f fVar2, g gVar) {
        this.f37726a = hVar;
        this.f37727b = cVar;
        this.f37728c = fVar2;
        this.f37729d = gVar;
    }
}
