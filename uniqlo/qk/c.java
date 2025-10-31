package qk;

import yq.j;

/* compiled from: ForceUpdateUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class c<T, R> implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f28512a;

    public c(b bVar) {
        this.f28512a = bVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        boolean z10;
        if (this.f28512a.f28505g < ((zm.a) obj).f39050a) {
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
