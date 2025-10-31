package xs;

import android.os.Looper;
import bt.p;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import ws.z1;

/* compiled from: HandlerDispatcher.kt */
/* loaded from: classes2.dex */
public final class a implements p {
    @Override // bt.p
    @NotNull
    public String a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // bt.p
    @NotNull
    public z1 b(@NotNull List<? extends p> list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new f(h.a(mainLooper));
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // bt.p
    public int c() {
        return 1073741823;
    }
}
