package jp.cafis.sppay.sdk.connector;

import android.content.Intent;
import com.facebook.stetho.common.Utf8Charset;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import jp.cafis.sppay.sdk.common.CSPContextManager;
import jp.cafis.sppay.sdk.connector.transfer.CSPWebViewStatus;
import jp.cafis.sppay.sdk.dto.CSPDto;
import jp.cafis.sppay.sdk.dto.CSPDtoUtilities;
import jp.cafis.sppay.sdk.dto.CSPResultDtoBase;
import jp.cafis.sppay.sdk.dto.account.CSPAccountDto;
import jp.cafis.sppay.sdk.dto.account.CSPAccountRegisterResultDto;
import jp.cafis.sppay.sdk.dto.account.bankpay.CSPAccountBankPayDto;
import jp.cafis.sppay.sdk.dto.account.instant.CSPAccountInstantDto;
import jp.cafis.sppay.sdk.dto.certification.CSPThreeDSecureResultDto;
import jp.cafis.sppay.sdk.dto.certification.CSPThreeDSecureVerifyResultDto;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public abstract class CSPConnectorBase implements CSPConnector {
    private String replaceJsonString(String str) {
        String replace = str.replace("\\", "");
        if ("\"".equals(replace.substring(0, 1))) {
            replace = replace.substring(1, replace.length());
        }
        if ("\"".equals(replace.substring(replace.length() - 1, replace.length()))) {
            return replace.substring(0, replace.length() - 1);
        }
        return replace;
    }

    private boolean transferBankPay(CSPAccountBankPayDto cSPAccountBankPayDto, CSPAccountRegisterResultDto cSPAccountRegisterResultDto) {
        if (cSPAccountRegisterResultDto.getFinanceURL() != null && cSPAccountRegisterResultDto.getFinanceURL().length() > 0) {
            if (cSPAccountRegisterResultDto.getMethod() != null && cSPAccountRegisterResultDto.getMethod().length() > 0) {
                if (cSPAccountRegisterResultDto.getPassingData() != null && cSPAccountRegisterResultDto.getPassingData().length() > 0) {
                    if (cSPAccountRegisterResultDto.getSessionInfo() != null && cSPAccountRegisterResultDto.getSessionInfo().length() > 0) {
                        Intent prepareAccountBankPayIntent = prepareAccountBankPayIntent(cSPAccountBankPayDto, cSPAccountRegisterResultDto);
                        cSPAccountBankPayDto.getDelegate().showWebPage(prepareAccountBankPayIntent);
                        try {
                            try {
                                CSPWebViewStatus take = CSPContextManager.getInstance().getQueue().take();
                                if (!take.getResult().booleanValue()) {
                                    if (take.getErrorCode() != null) {
                                        CSPDtoUtilities.setErrorWebViewError(cSPAccountRegisterResultDto, "Android", take.getErrorCode().toString(), take.getDescription());
                                    } else {
                                        CSPDtoUtilities.setErrorWebViewCanceled(cSPAccountRegisterResultDto);
                                    }
                                }
                            } catch (InterruptedException e10) {
                                CSPDtoUtilities.setErrorInternalError(cSPAccountRegisterResultDto, "Android", "CSPConnectorBase", "画面の処理に失敗しました。" + e10.getClass().getName() + " : " + e10.getMessage());
                            }
                            return cSPAccountRegisterResultDto.getResult();
                        } finally {
                            cSPAccountBankPayDto.getDelegate().dismissWebPage(prepareAccountBankPayIntent);
                        }
                    }
                    CSPDtoUtilities.setErrorResponseInvalidParameter(cSPAccountRegisterResultDto, "sessionInfo");
                    return cSPAccountRegisterResultDto.getResult();
                }
                CSPDtoUtilities.setErrorResponseInvalidParameter(cSPAccountRegisterResultDto, "passingData");
                return cSPAccountRegisterResultDto.getResult();
            }
            CSPDtoUtilities.setErrorResponseInvalidParameter(cSPAccountRegisterResultDto, "method");
            return cSPAccountRegisterResultDto.getResult();
        }
        CSPDtoUtilities.setErrorResponseInvalidParameter(cSPAccountRegisterResultDto, "financeURL");
        return cSPAccountRegisterResultDto.getResult();
    }

    private boolean transferInstant(CSPAccountInstantDto cSPAccountInstantDto, CSPAccountRegisterResultDto cSPAccountRegisterResultDto) {
        if (cSPAccountRegisterResultDto.getFinanceURL() != null && cSPAccountRegisterResultDto.getFinanceURL().length() > 0) {
            if (cSPAccountRegisterResultDto.getMethod() != null && cSPAccountRegisterResultDto.getMethod().length() > 0) {
                if (cSPAccountRegisterResultDto.getPassingData() != null && cSPAccountRegisterResultDto.getPassingData().length() > 0) {
                    if (cSPAccountRegisterResultDto.getSessionInfo() != null && cSPAccountRegisterResultDto.getSessionInfo().length() > 0) {
                        Intent prepareAccountInstantIntent = prepareAccountInstantIntent(cSPAccountInstantDto, cSPAccountRegisterResultDto);
                        cSPAccountInstantDto.getDelegate().showWebPage(prepareAccountInstantIntent);
                        try {
                            try {
                                CSPWebViewStatus take = CSPContextManager.getInstance().getQueue().take();
                                if (!take.getResult().booleanValue()) {
                                    if (take.getErrorCode() != null) {
                                        CSPDtoUtilities.setErrorWebViewError(cSPAccountRegisterResultDto, "Android", take.getErrorCode().toString(), take.getDescription());
                                    } else {
                                        CSPDtoUtilities.setErrorWebViewCanceled(cSPAccountRegisterResultDto);
                                    }
                                }
                            } catch (InterruptedException e10) {
                                CSPDtoUtilities.setErrorInternalError(cSPAccountRegisterResultDto, "Android", "CSPConnectorBase", "画面の処理に失敗しました。" + e10.getClass().getName() + " : " + e10.getMessage());
                            }
                            return cSPAccountRegisterResultDto.getResult();
                        } finally {
                            cSPAccountInstantDto.getDelegate().dismissWebPage(prepareAccountInstantIntent);
                        }
                    }
                    CSPDtoUtilities.setErrorResponseInvalidParameter(cSPAccountRegisterResultDto, "sessionInfo");
                    return cSPAccountRegisterResultDto.getResult();
                }
                CSPDtoUtilities.setErrorResponseInvalidParameter(cSPAccountRegisterResultDto, "passingData");
                return cSPAccountRegisterResultDto.getResult();
            }
            CSPDtoUtilities.setErrorResponseInvalidParameter(cSPAccountRegisterResultDto, "method");
            return cSPAccountRegisterResultDto.getResult();
        }
        CSPDtoUtilities.setErrorResponseInvalidParameter(cSPAccountRegisterResultDto, "financeURL");
        return cSPAccountRegisterResultDto.getResult();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3, types: [jp.cafis.sppay.sdk.api.account.credit.CSPAccountCreditDelegate] */
    private boolean transferThreeDSecure(CSPThreeDSecureResultDto cSPThreeDSecureResultDto, CSPThreeDSecureVerifyResultDto cSPThreeDSecureVerifyResultDto) {
        Intent prepareThreeDSecureIntent = prepareThreeDSecureIntent(cSPThreeDSecureResultDto);
        cSPThreeDSecureResultDto.getDelegate().showWebPage(prepareThreeDSecureIntent);
        try {
            try {
                CSPWebViewStatus take = CSPContextManager.getInstance().getQueue().take();
                if (!take.getResult().booleanValue()) {
                    if (take.getErrorCode() != null) {
                        CSPDtoUtilities.setErrorWebViewError(cSPThreeDSecureVerifyResultDto, "Android", take.getErrorCode().toString(), take.getDescription());
                    } else {
                        CSPDtoUtilities.setErrorWebViewCanceled(cSPThreeDSecureVerifyResultDto);
                    }
                } else {
                    convertToResponse(new JSONObject(replaceJsonString(take.getResultData())), cSPThreeDSecureVerifyResultDto);
                    if (cSPThreeDSecureVerifyResultDto.getStatusCode().intValue() == 200) {
                        cSPThreeDSecureVerifyResultDto.setResult(true);
                    }
                }
            } catch (InterruptedException e10) {
                CSPDtoUtilities.setErrorInternalError(cSPThreeDSecureVerifyResultDto, "Android", "CSPConnectorBase", "画面の処理に失敗しました。" + e10.getClass().getName() + " : " + e10.getMessage());
            } catch (Exception e11) {
                CSPDtoUtilities.setErrorInternalError(cSPThreeDSecureVerifyResultDto, "Android", "CSPConnectorBase", e11.getClass().getName() + " : " + e11.getMessage());
            }
            return cSPThreeDSecureVerifyResultDto.getResult();
        } finally {
            cSPThreeDSecureResultDto.getDelegate().dismissWebPage(prepareThreeDSecureIntent);
        }
    }

    public String convertToJson(Object obj, List<String> list) {
        JSONObject jSONObject = new JSONObject();
        HashMap hashMap = new HashMap();
        for (Field field : getFieldsFromClass(obj.getClass())) {
            field.setAccessible(true);
            hashMap.put(field.getName(), field.get(obj));
        }
        for (String str : list) {
            if (hashMap.containsKey(str)) {
                Object obj2 = hashMap.get(str);
                if (obj2 != null) {
                    jSONObject.put(str, obj2);
                }
            } else {
                throw new IllegalArgumentException();
            }
        }
        if (jSONObject.length() == 0) {
            return "{}";
        }
        return jSONObject.toString();
    }

    public String convertToQueryParam(CSPDto cSPDto, List<String> list) {
        HashMap hashMap = new HashMap();
        for (Field field : getFieldsFromClass(cSPDto.getClass())) {
            field.setAccessible(true);
            hashMap.put(field.getName(), field.get(cSPDto));
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str : list) {
            if (hashMap.containsKey(str)) {
                Object obj = hashMap.get(str);
                if (obj != null) {
                    if (sb2.length() == 0) {
                        sb2.append("?");
                    } else {
                        sb2.append("&");
                    }
                    sb2.append(encodeStr(str));
                    sb2.append("=");
                    sb2.append(encodeStr(obj.toString()));
                }
            } else {
                throw new IllegalArgumentException();
            }
        }
        if (sb2.length() < 1) {
            return "";
        }
        return sb2.toString();
    }

    public void convertToResponse(JSONObject jSONObject, Object obj) {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj2 = jSONObject.get(next);
            Field fieldFromClass = getFieldFromClass(obj.getClass(), next);
            if (fieldFromClass != null) {
                if (obj2 instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) obj2;
                    Class cls = (Class) ((ParameterizedType) fieldFromClass.getGenericType()).getActualTypeArguments()[0];
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        if (jSONArray.get(i10) instanceof Integer) {
                            arrayList.add(jSONArray.get(i10));
                        } else {
                            Object newInstance = cls.newInstance();
                            convertToResponse(jSONArray.getJSONObject(i10), newInstance);
                            arrayList.add(newInstance);
                        }
                    }
                    try {
                        fieldFromClass.set(obj, arrayList);
                    } catch (Exception unused) {
                        throw new IllegalArgumentException(fieldFromClass.getName());
                    }
                } else if (obj2 instanceof JSONObject) {
                    if (fieldFromClass.getType().equals(JSONObject.class)) {
                        fieldFromClass.set(obj, obj2);
                    } else {
                        Object newInstance2 = fieldFromClass.getType().newInstance();
                        convertToResponse((JSONObject) obj2, newInstance2);
                        try {
                            fieldFromClass.set(obj, newInstance2);
                        } catch (Exception unused2) {
                            throw new IllegalArgumentException(fieldFromClass.getName());
                        }
                    }
                } else {
                    try {
                        fieldFromClass.set(obj, obj2);
                    } catch (Exception unused3) {
                        throw new IllegalArgumentException(fieldFromClass.getName());
                    }
                }
            } else {
                throw new IllegalArgumentException(next);
            }
        }
    }

    public String encodeStr(String str) {
        return URLEncoder.encode(str, Utf8Charset.NAME).replace("+", "%20");
    }

    public Field getFieldFromClass(Class<?> cls, String str) {
        Field field = null;
        while (cls != null) {
            try {
                field = cls.getDeclaredField(str);
                field.setAccessible(true);
                break;
            } catch (NoSuchFieldException | SecurityException unused) {
                cls = cls.getSuperclass();
            }
        }
        return field;
    }

    public List<Field> getFieldsFromClass(Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        while (cls != null) {
            arrayList.addAll(Arrays.asList(cls.getDeclaredFields()));
            cls = cls.getSuperclass();
        }
        return arrayList;
    }

    public abstract Intent prepareAccountBankPayIntent(CSPAccountDto cSPAccountDto, CSPAccountRegisterResultDto cSPAccountRegisterResultDto);

    public abstract Intent prepareAccountInstantIntent(CSPAccountDto cSPAccountDto, CSPAccountRegisterResultDto cSPAccountRegisterResultDto);

    public abstract Intent prepareThreeDSecureIntent(CSPThreeDSecureResultDto cSPThreeDSecureResultDto);

    @Override // jp.cafis.sppay.sdk.connector.CSPConnector
    public boolean transfer(String str, CSPDto cSPDto, CSPResultDtoBase cSPResultDtoBase) {
        if (!"account_instant_register".equals(str) && !"account_instant_modify".equals(str)) {
            if ("threeds_request".equals(str)) {
                return transferThreeDSecure((CSPThreeDSecureResultDto) cSPDto, (CSPThreeDSecureVerifyResultDto) cSPResultDtoBase);
            }
            if (!"account_bankpay_register".equals(str) && !"account_bankpay_modify".equals(str)) {
                CSPDtoUtilities.setErrorInternalError(cSPResultDtoBase, "Android", "CSPConnectorBase", "画面の表示に失敗しました");
                return cSPResultDtoBase.getResult();
            }
            return transferBankPay((CSPAccountBankPayDto) cSPDto, (CSPAccountRegisterResultDto) cSPResultDtoBase);
        }
        return transferInstant((CSPAccountInstantDto) cSPDto, (CSPAccountRegisterResultDto) cSPResultDtoBase);
    }
}
