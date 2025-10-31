package k8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.message.entity.Message;
import com.fastretailing.data.message.entity.MessageResult;
import kotlin.jvm.internal.Intrinsics;
import wq.p;

/* compiled from: MessageRemoteV2.kt */
/* loaded from: classes.dex */
public final class o<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f20651a;

    public o(n nVar) {
        this.f20651a = nVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        String str;
        MessageResult messageResult;
        SPAResponseT it = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f20651a.getClass();
        if (it != null) {
            str = it.getStatus();
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        if (it == null || (messageResult = (MessageResult) it.getResult()) == null) {
            messageResult = new MessageResult();
        }
        return p.f(new Message(str, messageResult));
    }
}
