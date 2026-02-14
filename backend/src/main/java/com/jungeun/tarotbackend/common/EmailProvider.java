package com.jungeun.tarotbackend.common;

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class EmailProvider {
  private final JavaMailSender javaMailSender;
  private final String SUBJECT = "타로버블팁";

  public boolean sendCertificationMail(String email, String code, String expireMinutes, String expiredAt) {
    try {
      MimeMessage message = javaMailSender.createMimeMessage();
      MimeMessageHelper messageHelper = new MimeMessageHelper(message, true);
      String htmlContent = getCertificationMessage(code, expireMinutes, expiredAt);

      messageHelper.setTo(email);
      messageHelper.setSubject(SUBJECT + " 회원가입 인증 코드 : " + code);
      messageHelper.setText(htmlContent, true);

      javaMailSender.send(message);

    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }
    return true;
  }

  private String getCertificationMessage(String code, String expireMinutes, String expiredAt) {
    String certificationMessage = "";
    certificationMessage += "<table width='100%' height='100%' style='min-width:348px' border='0' cellspacing='0' cellpadding='0' lang='ko'>" +
        "  <tbody>" +
        "    <tr height='32' style='height:32px'>" +
        "      <td></td>" +
        "    </tr>" +
        "    <tr align='center'>" +
        "      <td>" +
        "        <div>" +
        "          <div></div>" +
        "        </div>" +
        "        <table border='0' cellspacing='0' cellpadding='0' style='padding-bottom:20px;max-width:516px;min-width:220px'>" +
        "          <tbody>" +
        "            <tr>" +
        "              <td width='8' style='width:8px'></td>" +
        "              <td>" +
        "                <div" +
        "                  style='border-style:solid;border-width:thin;border-color:#dadce0;border-radius:8px;padding:40px 20px'" +
        "                  align='center' class='m_8118718065846790395mdv2rw'>" +
        "                  <!-- <img" +
        "                    src='https://ci3.googleusercontent.com/meips/ADKq_NZa00tQPIx4fdFGtuHSHzYQ-whZFD7HWD3OhXR05fT4XqJ_Wca2erL9R9_382bPBUom-sDOVfi4G3FXbYaZsHsGqQUAL6-JIKgEzWlarZbeNSLveyc6EKOURFQhphfzG2ZAwLiyrJsC=s0-d-e1-ft#https://www.gstatic.com/images/branding/googlelogo/2x/googlelogo_color_74x24dp.png'" +
        "                    width='74' height='24' aria-hidden='true' style='margin-bottom:16px' alt='Google' class='CToWUd'" +
        "                    data-bit='iit'> -->" +
        "                  <div" +
        "                    style='font-family:'Google Sans',Roboto,RobotoDraft,Helvetica,Arial,sans-serif;border-bottom:thin solid #dadce0;color:rgba(0,0,0,0.87);line-height:32px;padding-bottom:24px;text-align:center;word-break:break-word'>" +
        "                    <div style='font-size:24px'>회원가입 인증 코드</div>" +
        "                  </div>" +
        "                  <div" +
        "                    style='font-family:Roboto-Regular,Helvetica,Arial,sans-serif;font-size:14px;color:rgba(0,0,0,0.87);line-height:24px;padding-top:20px;text-align:left'>" +
        "                    <a href='' target='_blank' style='color:#1e90ff; text-decoration: underline;'>타로버블팁 사이트</a>의 회원가입을 위해 이메일 인증이" +
        "                    요청되었습니다.<br><br>다음 코드를 사용하여 회원가입을 완료하세요.<br>" +
        "                    <div style='text-align:center;font-size:36px;margin-top:20px;line-height:44px'>" + code + "</div><br>코드는" + expireMinutes +
        "                    분 후 만료됩니다.<span style='color:#ff0000'> (" + expiredAt + " 까지 유효함)</span> <br><br>본인이 신청한 인증 요청 메일이 아니라면 이 이메일을 무시하셔도" +
        "                    됩니다." +
        "                  </div>" +
        "                </div>" +
        "                <div style='text-align:left'>" +
        "                  <div" +
        "                    style='font-family:Roboto-Regular,Helvetica,Arial,sans-serif;color:rgba(0,0,0,0.54);font-size:11px;line-height:18px;padding-top:12px;text-align:center'>" +
        "                    <div>이 이메일은 타로버블팁의 계정 및 서비스의 중요한 변경사항을 알려드리기 위해 발송되었습니다.</div>" +
        "                    <div style='direction:ltr'>© 2025 TaroBubbleTip</div>" +
        "                  </div>" +
        "                </div>" +
        "              </td>" +
        "              <td width='8' style='width:8px'></td>" +
        "            </tr>" +
        "          </tbody>" +
        "        </table>" +
        "      </td>" +
        "    </tr>" +
        "    <tr height='32' style='height:32px'>" +
        "      <td></td>" +
        "    </tr>" +
        "  </tbody>" +
        "</table>";
    return certificationMessage;
  }
}
