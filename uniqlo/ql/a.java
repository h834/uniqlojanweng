package ql;

import com.fastretailing.data.order.entity.OrderStatusResult;
import com.fastretailing.data.order.entity.local.OrderStatusCache;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;
import zr.b0;

/* compiled from: OrderStatusMapper.kt */
/* loaded from: classes2.dex */
public final class a implements x<rl.i, Pair<? extends OrderStatusResult, ? extends OrderStatusCache>> {
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v14 rl.m, still in use, count: 3, list:
          (r2v14 rl.m) from 0x0523: MOVE (r105v0 rl.m) = (r2v14 rl.m) (LINE:1316)
          (r2v14 rl.m) from 0x0433: MOVE (r105v2 rl.m) = (r2v14 rl.m) (LINE:1076)
          (r2v14 rl.m) from 0x03ff: MOVE (r105v4 rl.m) = (r2v14 rl.m) (LINE:1024)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:80)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:56)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:447)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final rl.i a(kotlin.Pair<? extends com.fastretailing.data.order.entity.OrderStatusResult, ? extends com.fastretailing.data.order.entity.local.OrderStatusCache> r108) {
        /*
            Method dump skipped, instructions count: 1653
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ql.a.a(java.lang.Object):java.lang.Object");
    }

    @Override // w7.x
    @NotNull
    public final List<rl.i> b(@NotNull List<? extends Pair<? extends OrderStatusResult, ? extends OrderStatusCache>> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        return b0.f39229a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        Pair entity = (Pair) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return b0.f39229a;
    }
}
