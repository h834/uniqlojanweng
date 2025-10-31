package in;

import gk.o;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationSettingFragment.kt */
/* loaded from: classes2.dex */
public final class r<T> implements yq.k {

    /* renamed from: a, reason: collision with root package name */
    public static final r<T> f17139a = new r<>();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.k
    public final boolean test(Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((gk.n) it.f21784a).h == o.a.NOTIFICATION_SETTING_UPDATE) {
            return true;
        }
        return false;
    }
}
