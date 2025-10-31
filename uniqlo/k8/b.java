package k8;

import com.fastretailing.data.message.entity.Message;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MessageDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class b<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j<Object> f20613a;

    public b(j<Object> jVar) {
        this.f20613a = jVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Message it = (Message) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        j<Object> jVar = this.f20613a;
        jVar.h.c(jVar.f20637d.a(it));
    }
}
