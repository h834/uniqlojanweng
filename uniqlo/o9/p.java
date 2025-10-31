package o9;

import android.view.KeyEvent;
import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lj.b;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class p implements View.OnKeyListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25748a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25749b;

    public /* synthetic */ p(Object obj, int i10) {
        this.f25748a = i10;
        this.f25749b = obj;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        int i11 = this.f25748a;
        Object obj = this.f25749b;
        switch (i11) {
            case 0:
                Function0 onEnterKey = (Function0) obj;
                Intrinsics.checkNotNullParameter(onEnterKey, "$onEnterKey");
                if (i10 != 66 || keyEvent.getAction() != 1) {
                    return false;
                }
                onEnterKey.invoke();
                return true;
            default:
                b.a listener = (b.a) obj;
                Intrinsics.checkNotNullParameter(listener, "$listener");
                if (i10 != 66 || keyEvent.getAction() != 1) {
                    return false;
                }
                listener.e();
                return true;
        }
    }
}
