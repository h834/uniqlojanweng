package x8;

import android.util.Log;
import com.fastretailing.data.store.entity.local.StoreCache;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreLocalBox.kt */
/* loaded from: classes.dex */
public final class k<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f35197a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f35198b;

    public k(long j10, l lVar) {
        this.f35197a = j10;
        this.f35198b = lVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        StoreCache it = (StoreCache) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Log.d("StoreLocalBox", "getStore : " + this.f35197a + " : " + it.b());
        return this.f35198b.f35200b.a(it.a());
    }
}
