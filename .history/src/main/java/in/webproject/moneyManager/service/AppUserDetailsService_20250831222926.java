package in.webproject.moneyManager.service;


import in.webproject.moneyManager.repository.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppUserDetailsService implements UserDetailsService {

    private final ProfileRepository profileRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{

        ProfileEntity existingProfile = profileRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("Profile not found with email: " + username));
        return existingProfile;
    }

}
