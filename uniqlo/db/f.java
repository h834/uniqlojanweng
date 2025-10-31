package db;

import android.content.Context;
import java.util.Set;
import java.util.concurrent.Semaphore;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public final class f extends y1.a {

    /* renamed from: j, reason: collision with root package name */
    public final Semaphore f11919j;

    /* renamed from: k, reason: collision with root package name */
    public final Set f11920k;

    public f(Context context, Set set) {
        super(context);
        this.f11919j = new Semaphore(0);
        this.f11920k = set;
    }
}
