package v8;

import kotlin.Pair;

/* compiled from: SearchDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class h<T> implements yq.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f33120a;

    public h(String str) {
        this.f33120a = str;
    }

    @Override // yq.k
    public final boolean test(Object obj) {
        Pair pair = (Pair) obj;
        String str = this.f33120a;
        if (str != null) {
            return str.contentEquals((CharSequence) pair.f21784a);
        }
        return true;
    }
}
