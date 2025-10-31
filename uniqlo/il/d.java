package il;

import kotlin.Pair;
import yq.j;

/* compiled from: MembershipUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class d<T, R> implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ tj.a f17070a;

    public d(tj.a aVar) {
        this.f17070a = aVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        return new Pair(this.f17070a, Boolean.valueOf(((Boolean) obj).booleanValue()));
    }
}
