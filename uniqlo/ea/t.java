package ea;

import java.util.Set;

/* compiled from: TransportFactoryImpl.java */
/* loaded from: classes.dex */
public final class t implements ba.i {

    /* renamed from: a, reason: collision with root package name */
    public final Set<ba.c> f12687a;

    /* renamed from: b, reason: collision with root package name */
    public final s f12688b;

    /* renamed from: c, reason: collision with root package name */
    public final v f12689c;

    public t(Set set, j jVar, v vVar) {
        this.f12687a = set;
        this.f12688b = jVar;
        this.f12689c = vVar;
    }

    @Override // ba.i
    public final u a(String str, ba.c cVar, ba.g gVar) {
        Set<ba.c> set = this.f12687a;
        if (set.contains(cVar)) {
            return new u(this.f12688b, str, cVar, gVar, this.f12689c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, set));
    }

    @Override // ba.i
    public final u b(a2.b bVar) {
        return a("FIREBASE_INAPPMESSAGING", new ba.c("proto"), bVar);
    }
}
