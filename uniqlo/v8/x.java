package v8;

import kotlin.Pair;

/* compiled from: SearchDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class x<T> implements yq.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f33191a;

    public x(String str) {
        this.f33191a = str;
    }

    @Override // yq.k
    public final boolean test(Object obj) {
        Pair pair = (Pair) obj;
        String str = this.f33191a;
        if (str != null) {
            return str.contentEquals((CharSequence) pair.f21784a);
        }
        return true;
    }
}
