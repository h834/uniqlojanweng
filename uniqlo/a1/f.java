package a1;

import androidx.credentials.playservices.HiddenActivity;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.c0;
import com.google.firebase.messaging.p;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements OnSuccessListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f130a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f131b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f130a = i10;
        this.f131b = obj;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        int i10 = this.f130a;
        Object obj2 = this.f131b;
        switch (i10) {
            case 0:
                Function1 tmp0 = (Function1) obj2;
                int i11 = HiddenActivity.f3059c;
                Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                tmp0.invoke(obj);
                return;
            default:
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) obj2;
                eb.a aVar = (eb.a) obj;
                c0 c0Var = FirebaseMessaging.f9928l;
                firebaseMessaging.getClass();
                if (aVar != null) {
                    p.b(aVar.f12705a);
                    firebaseMessaging.d();
                    return;
                }
                return;
        }
    }
}
