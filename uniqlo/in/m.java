package in;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationSettingFragment.kt */
/* loaded from: classes2.dex */
public final class m<T> implements yq.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f17134a;

    public m(l lVar) {
        this.f17134a = lVar;
    }

    @Override // yq.k
    public final boolean test(Object obj) {
        Integer num = (Integer) obj;
        Intrinsics.c(num);
        if (num.intValue() > 0) {
            l lVar = this.f17134a;
            if (lVar.f17132j0.m() > 0 && lVar.f17132j0.m() >= num.intValue()) {
                return true;
            }
        }
        return false;
    }
}
