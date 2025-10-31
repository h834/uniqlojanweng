package m9;

import h1.o;
import i9.j1;
import kotlin.jvm.functions.Function0;
import kotlin.text.r;
import u9.x0;
import y9.g;

/* compiled from: Function0.java */
/* loaded from: classes.dex */
public final class a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0309a f23141a;

    /* compiled from: Function0.java */
    /* renamed from: m9.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0309a {
    }

    public a(InterfaceC0309a interfaceC0309a) {
        this.f23141a = interfaceC0309a;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z10;
        String str;
        x0 x0Var = ((j1) this.f23141a).H;
        if (x0Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            o<String> oVar = x0Var.f32458q;
            String str2 = oVar.f15070b;
            if (str2 != null) {
                str = r.S(str2).toString();
            } else {
                str = null;
            }
            oVar.s(str);
            x0Var.u.c(g.f36739a);
        }
        return null;
    }
}
