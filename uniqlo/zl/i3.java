package zl;

import com.fastretailing.data.iq.entity.Bubble;
import com.fastretailing.data.iq.entity.Icon;
import com.fastretailing.data.preferences.entity.IqChatSetting;
import com.uniqlo.sg.catalogue.R;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductTabListViewModel.kt */
/* loaded from: classes2.dex */
public final class i3 extends ms.j implements Function1<Pair<? extends wk.a, ? extends IqChatSetting>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k3 f38670a;

    /* compiled from: ProductTabListViewModel.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38671a;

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
            f38671a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(k3 k3Var) {
        super(1);
        this.f38670a = k3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Pair<? extends wk.a, ? extends IqChatSetting> pair) {
        String string;
        Pair<? extends wk.a, ? extends IqChatSetting> pair2 = pair;
        Intrinsics.checkNotNullParameter(pair2, "<name for destructuring parameter 0>");
        wk.a aVar = (wk.a) pair2.f21784a;
        IqChatSetting iqChatSetting = (IqChatSetting) pair2.f21785b;
        k3 k3Var = this.f38670a;
        h1.o<String> oVar = k3Var.F;
        boolean f10 = lj.o0.f(aVar.f34372b.getBubbleText());
        Bubble bubble = aVar.f34372b;
        if (f10) {
            string = bubble.getBubbleText();
        } else {
            string = k3Var.f38719x.getString(R.string.text_app_iq_chat_default_wording);
            Intrinsics.c(string);
        }
        oVar.s(string);
        int i10 = a.f38671a[iqChatSetting.ordinal()];
        tr.b<Boolean> bVar = k3Var.f29724r;
        h1.o<Boolean> oVar2 = k3Var.f29723q;
        Icon icon = aVar.f34371a;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    Boolean bool = Boolean.FALSE;
                    oVar2.s(bool);
                    bVar.c(bool);
                    k3Var.x();
                }
            } else {
                oVar2.s(Boolean.valueOf(icon.getShow()));
                bVar.c(Boolean.valueOf(icon.getShow()));
                k3Var.x();
            }
        } else {
            oVar2.s(Boolean.valueOf(icon.getShow()));
            bVar.c(Boolean.valueOf(icon.getShow()));
            if (icon.getShow() && bubble.getShow()) {
                k3Var.F((String) lj.g.a(k3Var.F));
            } else {
                k3Var.x();
            }
        }
        return Unit.f21786a;
    }
}
