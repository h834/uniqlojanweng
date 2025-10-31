package v8;

import kotlin.Pair;

/* compiled from: SearchDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class z<T> implements yq.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f33193a;

    public z(String str) {
        this.f33193a = str;
    }

    @Override // yq.k
    public final boolean test(Object obj) {
        Pair pair = (Pair) obj;
        String str = this.f33193a;
        if (str != null) {
            return kotlin.text.n.h(str, (CharSequence) pair.f21784a);
        }
        return true;
    }
}
