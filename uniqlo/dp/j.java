package dp;

import com.fastretailing.data.iq.entity.Bubble;
import com.fastretailing.data.iq.entity.Icon;
import com.fastretailing.data.preferences.entity.IqChatSetting;
import com.uniqlo.sg.catalogue.R;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;

/* compiled from: BaseWebFragment.kt */
/* loaded from: classes2.dex */
public final class j extends ms.j implements Function1<Pair<? extends wk.a, ? extends IqChatSetting>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f12219a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f12220b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f12221c;

    /* compiled from: BaseWebFragment.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12222a;

        static {
            int[] iArr = new int[IqChatSetting.values().length];
            try {
                iArr[IqChatSetting.SHOW_ICON_AND_MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IqChatSetting.SHOW_ICON_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IqChatSetting.OFF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f12222a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(b bVar, String str, String str2) {
        super(1);
        this.f12219a = bVar;
        this.f12220b = str;
        this.f12221c = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Pair<? extends wk.a, ? extends IqChatSetting> pair) {
        String y10;
        Pair<? extends wk.a, ? extends IqChatSetting> pair2 = pair;
        Intrinsics.checkNotNullParameter(pair2, "<name for destructuring parameter 0>");
        wk.a aVar = (wk.a) pair2.f21784a;
        IqChatSetting iqChatSetting = (IqChatSetting) pair2.f21785b;
        b bVar = this.f12219a;
        xm.m L0 = bVar.L0();
        StringBuilder m4 = a2.p.m(bVar.E0().q0(), "?pageInfo=");
        m4.append(this.f12220b);
        m4.append("&appType=native_app");
        String sb2 = m4.toString();
        Intrinsics.checkNotNullParameter(sb2, "<set-?>");
        L0.u = sb2;
        int i10 = a.f12222a[iqChatSetting.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    xm.m L02 = bVar.L0();
                    Boolean bool = Boolean.FALSE;
                    L02.f29723q.s(bool);
                    bVar.L0().f29724r.c(bool);
                    bVar.L0().x();
                }
            } else {
                xm.m L03 = bVar.L0();
                L03.f29723q.s(Boolean.valueOf(aVar.f34371a.getShow()));
                xm.m L04 = bVar.L0();
                L04.f29724r.c(Boolean.valueOf(aVar.f34371a.getShow()));
                bVar.L0().x();
            }
        } else {
            xm.m L05 = bVar.L0();
            L05.f29723q.s(Boolean.valueOf(aVar.f34371a.getShow()));
            xm.m L06 = bVar.L0();
            Icon icon = aVar.f34371a;
            L06.f29724r.c(Boolean.valueOf(icon.getShow()));
            if (icon.getShow()) {
                Bubble bubble = aVar.f34372b;
                if (bubble.getShow()) {
                    xm.m L07 = bVar.L0();
                    if (o0.f(bubble.getBubbleText())) {
                        y10 = bubble.getBubbleText();
                    } else {
                        y10 = bVar.y(R.string.text_app_iq_chat_default_wording);
                        Intrinsics.c(y10);
                    }
                    L07.F(y10);
                }
            }
            bVar.L0().x();
        }
        if (!Intrinsics.a(this.f12221c, bVar.L0)) {
            xm.m L08 = bVar.L0();
            L08.f29724r.c(Boolean.FALSE);
        }
        return Unit.f21786a;
    }
}
