package in;

import gk.o;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationSettingFragment.kt */
/* loaded from: classes2.dex */
public final class p<T> implements yq.k {

    /* renamed from: a, reason: collision with root package name */
    public static final p<T> f17137a = new p<>();

    @Override // yq.k
    public final boolean test(Object obj) {
        gk.n it = (gk.n) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.h == o.a.NOTIFICATION_SETTING_GET) {
            return true;
        }
        return false;
    }
}
