package k8;

import aj.t;
import com.fastretailing.data.message.entity.Message;
import com.fastretailing.data.message.entity.MessageItem;
import com.fastretailing.data.message.entity.MessageResult;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import q8.w;
import wq.p;
import zr.z;

/* compiled from: MessageDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class d<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j<Object> f20617a;

    public d(j<Object> jVar) {
        this.f20617a = jVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        boolean z10;
        wq.b bVar;
        MessageItem messageItem;
        MessageItem messageItem2;
        Message message = (Message) obj;
        Intrinsics.checkNotNullParameter(message, "message");
        j<Object> jVar = this.f20617a;
        k kVar = jVar.f20635b;
        kVar.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        String str = null;
        try {
            FileWriter fileWriter = new FileWriter(kVar.f20642a, false);
            try {
                kVar.f20644c.k(message, fileWriter);
                Unit unit = Unit.f21786a;
                t.F(fileWriter, null);
                z10 = true;
            } finally {
            }
        } catch (IOException unused) {
            z10 = false;
        }
        if (z10) {
            List<MessageItem> items = message.getResult().getItems();
            if (items != null && (messageItem2 = (MessageItem) z.v(items)) != null) {
                jVar.h.c(jVar.f20637d.a(Message.copy$default(message, null, MessageResult.copy$default(message.getResult(), 0, null, zr.o.b(messageItem2), 3, null), 1, null)));
            }
            wq.d[] dVarArr = new wq.d[3];
            long currentTimeMillis = System.currentTimeMillis();
            w wVar = jVar.f20636c;
            dVarArr[0] = wVar.W(currentTimeMillis);
            dVarArr[1] = wVar.L(false);
            List<MessageItem> items2 = message.getResult().getItems();
            if (items2 != null && (messageItem = (MessageItem) z.v(items2)) != null) {
                str = messageItem.getId();
            }
            if (str == null) {
                str = "";
            }
            dVarArr[2] = wVar.d0(str);
            bVar = wq.b.j(dVarArr).l();
        } else {
            bVar = dr.f.f12276a;
            Intrinsics.c(bVar);
        }
        return bVar.d(p.f(message));
    }
}
