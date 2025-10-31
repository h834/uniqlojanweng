package a8;

import a8.i;
import com.fastretailing.data.devices.entity.DevicesAuthResult;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevicesDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class j<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Pair<String, String> f418a;

    public j(Pair<String, String> pair) {
        this.f418a = pair;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        DevicesAuthResult it = (DevicesAuthResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Pair<String, String> pair = this.f418a;
        String str = pair.f21784a;
        String str2 = pair.f21785b;
        String memberId = it.getMemberId();
        String sub = it.getSub();
        if (sub == null) {
            sub = "";
        }
        return new i.a(str, str2, memberId, sub);
    }
}
