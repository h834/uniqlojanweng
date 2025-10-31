package r9;

import h1.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* compiled from: BindingExt.kt */
/* loaded from: classes.dex */
public final class c0 extends k.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1.k f29502a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f29503b;

    public c0(h1.o oVar, w wVar) {
        this.f29502a = oVar;
        this.f29503b = wVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h1.k.a
    public final void e(int i10, @NotNull h1.k sender) {
        boolean z10;
        Intrinsics.checkNotNullParameter(sender, "sender");
        if (sender instanceof h1.o) {
            String receiver = (String) ((h1.o) sender).f15070b;
            if (receiver == null) {
                receiver = "";
            }
            int length = receiver.length();
            w wVar = this.f29503b;
            if (length >= 3) {
                if (!kotlin.text.n.p(receiver, "070") && !kotlin.text.n.p(receiver, "080") && !kotlin.text.n.p(receiver, "090")) {
                    z10 = false;
                } else if (receiver.length() >= 11) {
                    wVar.getClass();
                    Intrinsics.checkNotNullParameter(receiver, "$receiver");
                    z10 = new Regex("^0[789]0\\d{8}$").c(receiver);
                }
                wVar.f29585v.s(!z10);
                wVar.A();
                return;
            }
            z10 = true;
            wVar.f29585v.s(!z10);
            wVar.A();
            return;
        }
        throw new IllegalStateException("onPropertyChanged called with sender: " + sender.getClass().getSimpleName() + " which is not holder of listener: " + this.f29502a);
    }
}
