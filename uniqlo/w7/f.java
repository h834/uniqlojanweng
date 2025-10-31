package w7;

import android.app.Application;
import android.content.Context;
import android.content.res.AssetManager;
import kotlin.jvm.functions.Function0;

/* compiled from: DefaultLocalFactory.kt */
/* loaded from: classes.dex */
public final class f extends ms.j implements Function0<AssetManager> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f34077a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Application application) {
        super(0);
        this.f34077a = application;
    }

    @Override // kotlin.jvm.functions.Function0
    public final AssetManager invoke() {
        return this.f34077a.getAssets();
    }
}
