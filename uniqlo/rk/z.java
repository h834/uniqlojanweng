package rk;

import com.fastretailing.data.cms.entity.CmsDataType;
import java.util.TimerTask;

/* compiled from: Timer.kt */
/* loaded from: classes2.dex */
public final class z extends TimerTask {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f29888a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29889b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f29890c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f29891d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f29892e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f29893f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f29894i;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ CmsDataType f29895p;

    public z(u0 u0Var, String str, boolean z10, int i10, String str2, String str3, String str4, CmsDataType cmsDataType) {
        this.f29888a = u0Var;
        this.f29889b = str;
        this.f29890c = z10;
        this.f29891d = i10;
        this.f29892e = str2;
        this.f29893f = str3;
        this.f29894i = str4;
        this.f29895p = cmsDataType;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.f29888a.f29849y.b5(this.f29889b, this.f29890c, this.f29891d, this.f29892e, this.f29893f, this.f29894i, this.f29895p);
    }
}
