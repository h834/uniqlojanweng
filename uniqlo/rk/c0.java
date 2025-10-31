package rk;

import com.fastretailing.data.iq.entity.Bubble;
import com.fastretailing.data.iq.entity.Icon;
import com.fastretailing.data.preferences.entity.IqChatSetting;
import com.uniqlo.sg.catalogue.R;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HomeViewModel.kt */
/* loaded from: classes2.dex */
public final class c0 extends ms.j implements Function1<Pair<? extends wk.a, ? extends IqChatSetting>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f29738a;

    /* compiled from: HomeViewModel.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29739a;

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
            f29739a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(u0 u0Var) {
        super(1);
        this.f29738a = u0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Pair<? extends wk.a, ? extends IqChatSetting> pair) {
        String string;
        Pair<? extends wk.a, ? extends IqChatSetting> pair2 = pair;
        Intrinsics.checkNotNullParameter(pair2, "<name for destructuring parameter 0>");
        wk.a aVar = (wk.a) pair2.f21784a;
        IqChatSetting iqChatSetting = (IqChatSetting) pair2.f21785b;
        u0 u0Var = this.f29738a;
        h1.o<String> oVar = u0Var.Y;
        boolean f10 = lj.o0.f(aVar.f34372b.getBubbleText());
        Bubble bubble = aVar.f34372b;
        if (f10) {
            string = bubble.getBubbleText();
        } else {
            string = u0Var.f29848x.getString(R.string.text_app_iq_chat_default_wording);
            Intrinsics.c(string);
        }
        oVar.s(string);
        int i10 = a.f29739a[iqChatSetting.ordinal()];
        h1.o<Boolean> oVar2 = u0Var.X;
        h1.o<Boolean> oVar3 = u0Var.W;
        boolean z10 = true;
        Icon icon = aVar.f34371a;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    Boolean bool = Boolean.FALSE;
                    oVar3.s(bool);
                    oVar2.s(bool);
                }
            } else {
                oVar3.s(Boolean.valueOf(icon.getShow()));
                oVar2.s(Boolean.FALSE);
            }
        } else {
            oVar3.s(Boolean.valueOf(icon.getShow()));
            if (!icon.getShow() || !bubble.getShow()) {
                z10 = false;
            }
            oVar2.s(Boolean.valueOf(z10));
        }
        u0Var.L();
        return Unit.f21786a;
    }
}
