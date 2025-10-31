package dl;

import yq.j;

/* compiled from: MaintenanceModeUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class c<T, R> implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f12001a;

    public c(b bVar) {
        this.f12001a = bVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        boolean z10;
        zm.a aVar = (zm.a) obj;
        if (aVar.f39055f && this.f12001a.f11994g < aVar.f39056g) {
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
